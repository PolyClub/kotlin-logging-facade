plugins {
    alias(libs.plugins.kotlinMultiplatform)
    `maven-publish`
}

group = "games.polyclub.lib"
version = "2.0.1-SNAPSHOT"

val polyclubNexusReleaseUrl: String? by rootProject
val polyclubNexusSnapshotUrl: String? by rootProject
val polyclubNexusUser: String? by rootProject
val polyclubNexusPassword: String? by rootProject

val pcNexusReleaseUrl = polyclubNexusReleaseUrl ?: System.getenv("NEXUS_RELEASE")
val pcNexusSnapshotUrl = polyclubNexusSnapshotUrl ?: System.getenv("NEXUS_SNAPSHOT")
val pcNexusUser = polyclubNexusUser ?: System.getenv("NEXUS_USER")
val pcNexusPassword = polyclubNexusPassword ?: System.getenv("NEXUS_PASSWORD")

val githubUser: String? by project
val githubClassicToken: String? by project

val ghUser = githubUser ?: System.getenv("GITHUB_ACTOR")
val ghToken = githubClassicToken ?: System.getenv("GITHUB_TOKEN")

kotlin {
    jvm()
    js(IR)

    sourceSets {
        val commonTest by getting {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        val jvmMain by getting {
            dependencies {
                implementation(libs.slf4j.api)
            }
        }
    }
}

kotlin {
    targets.configureEach {
        compilations.configureEach {
            compileTaskProvider.configure {
                compilerOptions {
                    freeCompilerArgs.add("-Xexpect-actual-classes")
                }
            }
        }
    }
}

publishing {
    publications {
        repositories {
            val isSnapshot = version.toString().endsWith("-SNAPSHOT")
            if (!isSnapshot) {
                maven {
                    name = "GitHubPackages"
                    url = uri("https://maven.pkg.github.com/GameModsBR/kotlin-logging-facade")
                    credentials(PasswordCredentials::class) {
                        username = ghUser
                        password = ghToken
                    }
                }
            }

            maven {
                name = "GameModsNexus"
                url = uri((if (isSnapshot) polyclubNexusSnapshotUrl else polyclubNexusReleaseUrl) ?: "")
                credentials(PasswordCredentials::class) {
                    username = polyclubNexusUser
                    password = polyclubNexusPassword
                }
            }
        }
    }
}