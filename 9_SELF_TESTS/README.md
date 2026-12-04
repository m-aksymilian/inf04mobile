# 9_SELF_TESTS – checks of the toolbox itself (not needed at the exam)

[⬅ main playbook](../README.md)

Start the emulator (Android Studio → Device Manager → ▶), keep its screen unlocked, then double-click **`run_all_checks.bat`**. It:

1. **builds `component_check`** (`build_component_check.ps1`): every component from `3_COMPONENTS/*.md` becomes its own screen. The XML block is its layout, and the Kotlin blocks are pasted where their first comment line says, exactly like you would paste them. The start template is included too. The script also refreshes the catalog table in `3_COMPONENTS/README.md`.
2. **compiles everything**: all 10 exam tasks, the 6 practice apps and all 69 components, plus their tests. It's one Gradle build (`settings.gradle.kts` here includes every project's `app` module).
3. **runs the tests on the emulator**: each exam task's `ZadanieTest` (what the grading key checks), the practice apps' `WidokTest`, and `KomponentyTest`, which opens every component screen and clicks everything clickable.

It ends with `N passed, 0 failed`. Without an emulator, step 3 is skipped.

Needs a JDK 17 or 21 for Gradle 8.13. The script picks `%USERPROFILE%\.jdks\jbr-21…` (the JDK Android Studio uses for Gradle). Android Studio's own `jbr` folder may be Java 25, which is too new.
`component_check/` is generated, so it's not in git.
