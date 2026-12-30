import build.workspace.WorkspaceCatalogCoordinates

plugins {
    id("education.cccp.build.gradle-plugin")
    id("education.cccp.build.publishing")
    id("education.cccp.build.functional-test")
    id("education.cccp.build.cucumber")
    id("education.cccp.build.quality")
}

group = "education.cccp"
version = libs.plugins.review.get().version

// PINS-BOM-5 — channel-aware workspace-bom platform derived from the `ws` catalogue.
val workspaceBomPlatform: String =
    WorkspaceCatalogCoordinates.workspaceBomNotation(
        providers.gradleProperty("channel").getOrElse("central"),
        ws.versions.workspace.bom.get(),
    )

dependencies {
    compileOnly(platform(workspaceBomPlatform))
    testImplementation(platform(workspaceBomPlatform))

    implementation(kotlin("stdlib-jdk8"))

    // Tests unitaires
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly(libs.junit.platform.launcher)
    testImplementation(libs.slf4j.api)
    testRuntimeOnly(libs.logback.classic)
    testImplementation(libs.assertj.core)
    testImplementation(libs.mockito.kotlin)
    testImplementation(libs.mockito.junit.jupiter)

    // Cucumber BDD
    testImplementation(libs.bundles.cucumber)
}

gradlePlugin {
    website.set("https://github.com/cccp-education/review-gradle/")
    vcsUrl.set("https://github.com/cccp-education/review-gradle.git")

    plugins {
        create("review") {
            id = libs.plugins.review.get().pluginId
            implementationClass = "review.ReviewPlugin"
            displayName = "Review Plugin"
            description = "Gradle plugin for AI-assisted code review of pull requests (PR diff analysis, quality score, quality gates, consolidated report)."
            tags.set(listOf("review", "code-review", "pull-request", "ai", "quality-gate", "github"))
        }
    }
}

publishingConventions {
    publicationType = "PLUGIN"
}

publishing {
    repositories {
        mavenCentral()
    }
}