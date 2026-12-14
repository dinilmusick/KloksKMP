plugins {
    kotlin("multiplatform") version "2.0.21"
    `maven-publish`
}

group = "com.dinilmusick.ultrstarmada"
version = "0.2.0"

repositories {
    mavenLocal()
    mavenCentral()
    maven {
        name = "GitHubPackagesGut"
        url = uri("https://maven.pkg.github.com/dinilmusick/GutKMP")
        credentials {
            username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
            password = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
        }
    }
    maven {
        name = "GitHubPackagesKrnl"
        url = uri("https://maven.pkg.github.com/dinilmusick/KrnlKMP")
        credentials {
            username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
            password = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
        }
    }
    maven {
        name = "GitHubPackagesFrnl"
        url = uri("https://maven.pkg.github.com/dinilmusick/FrnlKMP")
        credentials {
            username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
            password = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
        }
    }
}

kotlin {
    jvmToolchain(17)
    jvm()
    iosArm64()
    iosSimulatorArm64()
    iosX64()

    sourceSets {
        val commonMain by getting {
            dependencies {
                api("com.dinilmusick.ultrstarmada:gut-kmp:0.2.0")
                api("com.dinilmusick.ultrstarmada:krnl-kmp:0.2.0")
                api("com.dinilmusick.ultrstarmada:frnl-kmp:0.2.0")
            }
        }
        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/dinilmusick/KloksKMP")
            credentials {
                username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
                password = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
            }
        }
    }
}
