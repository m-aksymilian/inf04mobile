# Checks the whole toolbox (not needed at the exam):
#   1. builds component_check from 3_COMPONENTS (+ refreshes the catalog in 3_COMPONENTS/README.md)
#   2. compiles every project in 1_EXAM_TASKS, 2_PRACTICE and component_check (apps + tests)
#   3. if an emulator / phone is connected (adb devices): runs every Espresso test on it
# Usage: start the emulator in Android Studio (Device Manager), then double-click run_all_checks.bat
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot

# Gradle 8.13 needs Java 17-24. Android Studio's own JBR can be newer, so prefer ~/.jdks/jbr-21*
if (-not $env:JAVA_HOME -or -not (Test-Path "$env:JAVA_HOME\bin\java.exe")) {
    $candidates = @()
    $candidates += Get-ChildItem "$env:USERPROFILE\.jdks" -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -match '(jbr|jdk)-?(17|21)' }
    $candidates += Get-Item "C:\Program Files\Android\Android Studio\jbr" -ErrorAction SilentlyContinue
    if ($candidates.Count -eq 0) { throw 'No JDK found: set JAVA_HOME to a JDK 17 or 21.' }
    $env:JAVA_HOME = $candidates[0].FullName
}
Write-Host "JAVA_HOME = $env:JAVA_HOME"

$sdk = if ($env:ANDROID_HOME) { $env:ANDROID_HOME } else { "$env:LOCALAPPDATA\Android\Sdk" }
Set-Content -Path local.properties -Value ("sdk.dir=" + ($sdk -replace '\\', '/')) -Encoding ASCII

Write-Host "`n=== 1. component_check ===" -ForegroundColor Cyan
& (Join-Path $PSScriptRoot 'build_component_check.ps1')

Write-Host "`n=== 2. compile everything ===" -ForegroundColor Cyan
& .\gradlew.bat assembleDebug assembleDebugAndroidTest --console=plain -q
if ($LASTEXITCODE -ne 0) { Write-Host 'COMPILATION FAILED (see the errors above)' -ForegroundColor Red; exit 1 }
Write-Host 'All projects and components compile.' -ForegroundColor Green

Write-Host "`n=== 3. tests on the emulator ===" -ForegroundColor Cyan
$adb = Join-Path $sdk 'platform-tools\adb.exe'
$devices = & $adb devices | Select-String "`tdevice$"
if (-not $devices) {
    Write-Host 'No emulator / device connected: skipped. Start one in Android Studio -> Device Manager and run again.' -ForegroundColor Yellow
    exit 0
}
# one app at a time on the emulator (parallel tests would fight over the screen)
& .\gradlew.bat connectedDebugAndroidTest --continue --console=plain -q --no-parallel
$failed = $LASTEXITCODE -ne 0

# count results from the JUnit XML reports
$passed = 0; $failures = 0
$repo = Split-Path $PSScriptRoot -Parent
$resultDirs = @(Get-Item "$repo\*\*\app\build\outputs\androidTest-results\connected", "$PSScriptRoot\component_check\app\build\outputs\androidTest-results\connected" -ErrorAction SilentlyContinue)
$reports = $resultDirs | ForEach-Object { Get-ChildItem $_.FullName -Recurse -Filter 'TEST-*.xml' }
foreach ($r in $reports) {
    [xml]$x = Get-Content $r.FullName
    $suite = $x.testsuite
    $passed += [int]$suite.tests - [int]$suite.failures - [int]$suite.errors - [int]$suite.skipped
    $failures += [int]$suite.failures + [int]$suite.errors
}
$color = if ($failures -eq 0 -and -not $failed) { 'Green' } else { 'Red' }
Write-Host "`n$passed passed, $failures failed" -ForegroundColor $color
if ($failures -gt 0 -or $failed) { exit 1 }
