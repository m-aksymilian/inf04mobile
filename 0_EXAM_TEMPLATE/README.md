# 0_EXAM_TEMPLATE – the base program

What Android Studio creates with **New Project → Empty Views Activity** (Kotlin, min SDK 24). Every project in `1_EXAM_TASKS` and `2_PRACTICE` starts as a copy of this.

The only files you edit at the exam:
- `app/src/main/res/layout/activity_main.xml`: the layout (root has `android:id="@+id/main"`, **keep it**)
- `app/src/main/java/com/example/<name>/MainActivity.kt`: the code. Write your code **below** the insets block in `onCreate`.
- `app/src/main/res/drawable/`: images from the exam archive
- optionally `res/values/themes.xml` **and** `res/values-night/themes.xml`: change `DayNight` → `Light` if the emulator is in dark mode (change both files)

Everything else (Gradle files, manifest, icons) stays untouched.
