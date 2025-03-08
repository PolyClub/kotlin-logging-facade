plugins {
    alias(libs.plugins.kotlinMultiplatform)
    `maven-publish`
}

group = "games.polyclub.lib"
version = "2.0.0"

val polyclubNexusReleaseUrl: String? by rootProject
val polyclubNexusSnapshotUrl: String? by rootProject
val polyclubNexusUser: String? by rootProject
val polyclubNexusPassword: String? by rootProject

val githubUser: String? by project
val githubClassicToken: String? by project

val ghUser = githubUser ?: project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
val ghToken = githubClassicToken ?: project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")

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
                implementation("org.slf4j:slf4j-api:2.0.17")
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