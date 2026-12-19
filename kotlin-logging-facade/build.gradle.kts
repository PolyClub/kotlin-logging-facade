import org.gradle.api.attributes.java.TargetJvmVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    `maven-publish`
}

group = "games.polyclub.lib"
version = "2.1.0-SNAPSHOT"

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
    jvm {
        attributes.attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 8)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_1_8)
            if (JavaVersion.current().isJava9Compatible) {
                freeCompilerArgs.add("-Xjdk-release=8")
            }
        }
    }
    js(IR) {
        nodejs()
    }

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

        val jvmTest by getting {
            dependencies {
                implementation(libs.slf4j.jdk14)
            }
        }
    }
}

plugins.withId("java-base") {
    extensions.configure<JavaPluginExtension> {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

tasks.withType<JavaCompile>().configureEach {
    if (JavaVersion.current().isJava9Compatible) {
        options.release.set(8)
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

tasks.withType<Test>().configureEach {
    // Run the tests on a JDK 8 toolchain when -PtestOnJava8 is set (see the CI workflow).
    if (providers.gradleProperty("testOnJava8").isPresent) {
        javaLauncher.set(javaToolchains.launcherFor {
            languageVersion.set(JavaLanguageVersion.of(8))
        })
    }
}

publishing {
    publications {
        repositories {
            val isSnapshot = version.toString().endsWith("-SNAPSHOT")
            if (!isSnapshot) {
                maven {
                    name = "GitHubPackages"
                    url = uri("https://maven.pkg.github.com/PolyClub/kotlin-logging-facade")
                    credentials(PasswordCredentials::class) {
                        username = ghUser
                        password = ghToken
                    }
                }
            }

            maven {
                name = "PolyClubNexus"
                // Only set the URL when it is configured; Gradle 9 rejects an empty URI (e.g. on CI without secrets).
                val nexusUrl = if (isSnapshot) pcNexusSnapshotUrl else pcNexusReleaseUrl
                if (!nexusUrl.isNullOrBlank()) {
                    url = uri(nexusUrl)
                }
                credentials(PasswordCredentials::class) {
                    username = pcNexusUser
                    password = pcNexusPassword
                }
            }
        }
    }
}
