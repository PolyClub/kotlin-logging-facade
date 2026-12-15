import org.gradle.api.attributes.java.TargetJvmVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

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
    jvm {
        attributes.attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 8)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_1_8)
            if (JavaVersion.current().isJava9Compatible) {
                freeCompilerArgs.add("-Xjdk-release=8")
            }
        }
    }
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
                val target = if (isSnapshot) pcNexusSnapshotUrl else pcNexusReleaseUrl
                if (target != null) url = uri(target)
                credentials(PasswordCredentials::class) {
                    username = pcNexusUser
                    password = pcNexusPassword
                }
            }
        }
    }
}
