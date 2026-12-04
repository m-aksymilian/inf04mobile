# Builds 9_SELF_TESTS/component_check: one Activity per component from 3_COMPONENTS/*.md
# (the XML block = its layout, the Kotlin blocks pasted where their first comment line says),
# plus the start template. Also rewrites the catalog table in 3_COMPONENTS/README.md.
# Run from anywhere: powershell -ExecutionPolicy Bypass -File build_component_check.ps1
$ErrorActionPreference = 'Stop'
$selfTests = $PSScriptRoot
$repo = Split-Path $selfTests -Parent
$componentsDir = Join-Path $repo '3_COMPONENTS'
$out = Join-Path $selfTests 'component_check'
$utf8 = New-Object System.Text.UTF8Encoding $false

function Write-Utf8($path, $text) {
    $dir = Split-Path $path -Parent
    if (-not (Test-Path $dir)) { New-Item -ItemType Directory -Force $dir | Out-Null }
    [System.IO.File]::WriteAllText($path, $text, $utf8)
}

function Get-Anchor($heading) {
    $a = $heading.ToLower() -replace '[^\p{L}\p{N} _-]', ''
    return ($a -replace ' ', '-')
}

# ---------- 1. parse the markdown ----------
$components = @()
foreach ($file in Get-ChildItem $componentsDir -Filter '*.md' | Where-Object { $_.Name -match '^\d\d_' } | Sort-Object Name) {
    $text = [System.IO.File]::ReadAllText($file.FullName, $utf8) -replace "`r`n", "`n"
    $sections = [regex]::Split($text, '(?m)^### ') | Select-Object -Skip 1
    foreach ($section in $sections) {
        $heading = ($section -split "`n")[0].Trim()
        if ($heading -notmatch '^([A-Z]{3}-\d\d) \u00B7 (.+)$') { continue }
        $c = [ordered]@{
            Id = $Matches[1]; Title = $Matches[2]; Heading = $heading; File = $file.Name
            Xml = ''; Imports = @(); Fields = ''; OnCreate = ''; Functions = ''; Classes = ''; UseFor = ''; CheckWith = ''
        }
        if ($section -match '(?m)^Use for: (.+)$') { $c.UseFor = $Matches[1] }
        if ($section -match '<!-- check-with: ([A-Z]{3}-\d\d) -->') { $c.CheckWith = $Matches[1] }
        foreach ($m in [regex]::Matches($section, '(?s)```(xml|kotlin)\n(.*?)```')) {
            $lang = $m.Groups[1].Value
            $code = $m.Groups[2].Value
            if ($lang -eq 'xml') { $c.Xml = $code; continue }
            $lines = $code -split "`n"
            $label = $lines[0]
            $body = ($lines | Select-Object -Skip 1) -join "`n"
            if ($label -match '^// IMPORTY') { $c.Imports += ($lines | Select-Object -Skip 1 | Where-Object { $_ -match '^import ' }) }
            elseif ($label -match '^// POLA') { $c.Fields += $body + "`n" }
            elseif ($label -match '^// W onCreate') { $c.OnCreate += $body + "`n" }
            elseif ($label -match '^// FUNKCJE') { $c.Functions += $body + "`n" }
            elseif ($label -match '^// KLASA') { $c.Classes += $body + "`n" }
            else { throw "$($c.Id): Kotlin block without a known first line: $label" }
        }
        $components += New-Object PSObject -Property $c
    }
}
Write-Host "Components found: $($components.Count)"

# ---------- 2. fresh project from 0_BASE ----------
if (Test-Path $out) { Remove-Item -Recurse -Force $out }
$app = Join-Path $out 'app'
New-Item -ItemType Directory -Force $app | Out-Null
Copy-Item (Join-Path $repo '0_BASE\app\build.gradle.kts') $app
Copy-Item (Join-Path $repo '0_BASE\app\proguard-rules.pro') $app
Copy-Item -Recurse (Join-Path $repo '0_BASE\app\src\main\res') (Join-Path $app 'src\main\res')
Remove-Item (Join-Path $app 'src\main\res\layout\activity_main.xml')
$gradle = [System.IO.File]::ReadAllText((Join-Path $app 'build.gradle.kts'), $utf8) -replace 'com\.example\.baza', 'com.example.komponenty'
Write-Utf8 (Join-Path $app 'build.gradle.kts') $gradle
foreach ($theme in @('values\themes.xml', 'values-night\themes.xml')) {
    $p = Join-Path $app "src\main\res\$theme"
    Write-Utf8 $p (([System.IO.File]::ReadAllText($p, $utf8)) -replace 'DayNight', 'Light')
}
# images used by the components
$drawableSrc = Join-Path $repo '2_PRACTICE\02_images_counter_dice\app\src\main\res\drawable'
foreach ($img in @('obraz.jpg', 'kosc0.png', 'kosc1.png', 'kosc2.png', 'kosc3.png', 'kosc4.png', 'kosc5.png', 'kosc6.png')) {
    Copy-Item (Join-Path $drawableSrc $img) (Join-Path $app 'src\main\res\drawable')
}

$baseImports = @(
    'import android.os.Bundle',
    'import androidx.activity.enableEdgeToEdge',
    'import androidx.appcompat.app.AppCompatActivity',
    'import androidx.core.view.ViewCompat',
    'import androidx.core.view.WindowInsetsCompat',
    'import com.example.komponenty.R'
)
$insets = @'
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.LAYOUT)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
'@ -replace "`r`n", "`n"

function Indent($text, $spaces) {
    $pad = ' ' * $spaces
    return (($text.TrimEnd() -split "`n") | ForEach-Object { if ($_.Trim() -eq '') { '' } else { $pad + $_ } }) -join "`n"
}

$byId = @{}
foreach ($c in $components) { $byId[$c.Id] = $c }

$activities = @()
foreach ($c in $components) {
    $pkg = ($c.Id -replace '-', '').ToLower()          # LAY-01 -> lay01
    $layout = "k_$pkg"
    $xml = $c.Xml
    if ($xml -eq '' -and $c.CheckWith -ne '') { $xml = $byId[$c.CheckWith].Xml }
    if ($xml -match 'android:id="@\+id/main"') {
        $layoutText = $xml
    } else {
        $layoutText = "<?xml version=""1.0"" encoding=""utf-8""?>`n<LinearLayout xmlns:android=""http://schemas.android.com/apk/res/android""`n    android:id=""@+id/main""`n    android:layout_width=""match_parent""`n    android:layout_height=""match_parent""`n    android:orientation=""vertical"">`n`n$xml`n</LinearLayout>`n"
    }
    Write-Utf8 (Join-Path $app "src\main\res\layout\$layout.xml") $layoutText

    $imports = ($baseImports + $c.Imports) | Sort-Object -Unique
    $kt = "package com.example.komponenty.$pkg`n`n" + ($imports -join "`n") + "`n`n"
    if ($c.Classes -ne '') { $kt += $c.Classes.TrimEnd() + "`n`n" }
    $kt += "// $($c.Id) $($c.Title)`nclass KomponentActivity : AppCompatActivity() {`n"
    if ($c.Fields -ne '') { $kt += (Indent $c.Fields 4) + "`n`n" }
    $kt += "    override fun onCreate(savedInstanceState: Bundle?) {`n" + ($insets -creplace 'LAYOUT', $layout)
    if ($c.OnCreate -ne '') { $kt += "`n" + (Indent $c.OnCreate 8) + "`n" }
    $kt += "    }`n"
    if ($c.Functions -ne '') { $kt += "`n" + (Indent $c.Functions 4) + "`n" }
    $kt += "}`n"
    Write-Utf8 (Join-Path $app "src\main\java\com\example\komponenty\$pkg\KomponentActivity.kt") $kt
    $activities += [PSCustomObject]@{ Id = $c.Id; Pkg = $pkg }
}

# start template (package line replaced, layout renamed)
$tplDir = Join-Path $componentsDir '00_start_template'
$tplKt = [System.IO.File]::ReadAllText((Join-Path $tplDir 'MainActivity.kt'), $utf8) -replace "`r`n", "`n"
$tplKt = $tplKt -replace '(?m)^package .*$', "package com.example.komponenty.start`n`nimport com.example.komponenty.R"
$tplKt = $tplKt -replace 'R\.layout\.activity_main', 'R.layout.k_start'
Write-Utf8 (Join-Path $app 'src\main\java\com\example\komponenty\start\MainActivity.kt') $tplKt
Copy-Item (Join-Path $tplDir 'activity_main.xml') (Join-Path $app 'src\main\res\layout\k_start.xml')

# manifest
$entries = "        <activity android:name="".start.MainActivity"" android:exported=""true"">`n            <intent-filter>`n                <action android:name=""android.intent.action.MAIN"" />`n                <category android:name=""android.intent.category.LAUNCHER"" />`n            </intent-filter>`n        </activity>`n"
foreach ($a in $activities) { $entries += "        <activity android:name="".$($a.Pkg).KomponentActivity"" />`n" }
$manifest = [System.IO.File]::ReadAllText((Join-Path $repo '0_BASE\app\src\main\AndroidManifest.xml'), $utf8) -replace "`r`n", "`n"
$manifest = [regex]::Replace($manifest, '(?s)        <activity.*</activity>\n', $entries)
Write-Utf8 (Join-Path $app 'src\main\AndroidManifest.xml') $manifest

# smoke test: open every screen and click everything that has a click handler
$tests = ''
foreach ($a in $activities) {
    $tests += "    @Test`n    fun $($a.Pkg)() {`n        sprawdz(com.example.komponenty.$($a.Pkg).KomponentActivity::class.java)`n    }`n`n"
}
$testKt = @"
package com.example.komponenty

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

// GENERATED by build_component_check.ps1 - opens every component screen and clicks every clickable view
@RunWith(AndroidJUnit4::class)
class KomponentyTest {

    private fun <T : Activity> sprawdz(klasa: Class<T>) {
        ActivityScenario.launch(klasa).use { scenariusz ->
            scenariusz.onActivity { aktywnosc ->
                kliknijWszystko(aktywnosc.findViewById(R.id.main))
            }
        }
    }

    private fun kliknijWszystko(widok: View) {
        if (widok is ViewGroup && widok !is AdapterView<*>) {
            for (i in 0 until widok.childCount) {
                kliknijWszystko(widok.getChildAt(i))
            }
        }
        if (widok.hasOnClickListeners()) {
            widok.performClick()
        }
    }

    @Test
    fun start() {
        sprawdz(com.example.komponenty.start.MainActivity::class.java)
    }

$tests}
"@ -replace "`r`n", "`n"
Write-Utf8 (Join-Path $app 'src\androidTest\java\com\example\komponenty\KomponentyTest.kt') $testKt

# ---------- 3. catalog table in 3_COMPONENTS/README.md ----------
$rows = "| ID | Component | Use for |`n|---|---|---|`n"
foreach ($c in $components) {
    $use = $c.UseFor -replace '\|', '/'
    $rows += "| [$($c.Id)]($($c.File)#$(Get-Anchor $c.Heading)) | $($c.Title) | $use |`n"
}
$readmePath = Join-Path $componentsDir 'README.md'
$readme = [System.IO.File]::ReadAllText($readmePath, $utf8) -replace "`r`n", "`n"
$readme = [regex]::Replace($readme, '(?s)<!-- CATALOG START -->.*<!-- CATALOG END -->', ("<!-- CATALOG START -->`n$rows<!-- CATALOG END -->").Replace('$', '$$'))
Write-Utf8 $readmePath $readme

Write-Host "component_check generated: $($activities.Count) components + start template"
