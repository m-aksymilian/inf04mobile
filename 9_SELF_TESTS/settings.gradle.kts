// One Gradle build that contains the "app" module of every project in the toolbox,
// so a single command compiles (and tests) everything. Used by run_all_checks.ps1.
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "SelfTests"

val repo = rootDir.parentFile
for (group in listOf("1_EXAM_TASKS", "2_PRACTICE")) {
    val projects = repo.resolve(group).listFiles() ?: emptyArray()
    for (dir in projects.sortedBy { it.name }) {
        if (dir.resolve("app/build.gradle.kts").exists()) {
            val name = ":" + dir.name.replace(Regex("[^A-Za-z0-9_]"), "_")
            include(name)
            project(name).projectDir = dir.resolve("app")
        }
    }
}

// generated from 3_COMPONENTS by build_component_check.ps1
if (rootDir.resolve("component_check/app/build.gradle.kts").exists()) {
    include(":component_check")
    project(":component_check").projectDir = rootDir.resolve("component_check/app")
}
