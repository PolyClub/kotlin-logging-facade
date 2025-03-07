import com.vanniktech.maven.publish.SonatypeHost
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.vanniktech.mavenPublish)
    `maven-publish`
}

group = "games.polyclub.lib"
version = "1.0.1"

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

mavenPublishing {
    publishToMavenCentral(SonatypeHost.CENTRAL_PORTAL)

    signAllPublications()

    coordinates(group.toString(), "library", version.toString())

    pom {
        name = "Kotlin Logging Facade"
        description = "KLF is a kotlin multiplatform library similar to SLF4J but for Kotlin targets"
        inceptionYear = "2025"
        url = "https://github.com/GameModsBR/kotlin-logging-facade"
        licenses {
            license {
                name = "Apache License, Version 2.0"
                url = "http://www.apache.org/licenses/"
                distribution = "repo"
            }
        }
        developers {
            developer {
                id = "Polyana-F"
                name = "Polyana Fontes"
                url = "https://github.com/Polyana-F"
            }
        }
        scm {
            url = "https://github.com/GameModsBR/kotlin-logging-facade"
            connection = "https://github.com/GameModsBR/kotlin-logging-facade.git"
            developerConnection = "https://github.com/GameModsBR/kotlin-logging-facade.git"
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
            maven {
                name = "GitHubPackages"
                url = uri("https://maven.pkg.github.com/GameModsBR/kotlin-logging-facade")
                credentials(PasswordCredentials::class) {
                    username = System.getenv("GITHUB_ACTOR")
                    password = System.getenv("GITHUB_TOKEN")
                }
            }
        }
    }
}