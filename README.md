# Kotlin Logging Facade (KLF) <img src="https://upload.wikimedia.org/wikipedia/commons/0/06/Kotlin_Icon.svg" width="30">  <img src="https://upload.wikimedia.org/wikipedia/commons/6/6a/JavaScript-logo.png" width="30">  <img src="https://upload.wikimedia.org/wikipedia/commons/1/18/OpenJDK_logo.svg" width="80">
[![ver](https://img.shields.io/maven-central/v/com.diamondedge/logging)](https://repo1.maven.org/maven2/com/diamondedge/logging/)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.1.10-blue.svg?logo=kotlin)](http://kotlinlang.org)
![kmm](https://img.shields.io/badge/Multiplatform-JS%20JVM-blue)
[![License](https://img.shields.io/badge/License-Apache--2.0-blue)](http://www.apache.org/licenses/LICENSE-2.0)

Kotlin Logging Facade (KLF) is a Kotlin Multiplatform library that provides a unified logging interface across JVM and JavaScript platforms. It serves as a flexible and efficient alternative to existing logging solutions, offering both inline and interface-based logging options.

## Features

- **Multiplatform Support**: Compatible with JVM and JavaScript platforms.
- **Unified Logging Interface**: Consistent API for logging across different platforms.
- **Inline Logging**: Utilizes Kotlin's inline functions for efficient logging on the JVM.
- **Flexible Logger Creation**: Allows custom logger implementations through an open interface.
- **Integration with Popular Loggers**: Supports SLF4J on JVM and a simple console logger on JavaScript.

## Installation

To include KLF in your project, you can choose between GitHub Packages or JitPack for dependency resolution.

### Using GitHub Packages

1. **Add the GitHub Packages repository to your `build.gradle.kts`:**

   ```kotlin
   repositories {
       mavenCentral()
       maven {
           url = uri("https://maven.pkg.github.com/GameModsBR/kotlin-logging-facade")
           credentials {
               username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
               password = project.findProperty("gpr.token") as String? ?: System.getenv("GITHUB_TOKEN")
           }
       }
   }
   ```

2. **Add the KLF dependency:**

   ```kotlin
   dependencies {
       implementation("games.polyclub.lib:kotlin-logging-facade:1.0.0")
   }
   ```

   Replace `1.0.0` with the desired version.
   
   Latest version: https://github.com/GameModsBR/kotlin-logging-facade/packages/2428823

### Using JitPack

1. **Add JitPack repository to your `build.gradle.kts`:**

   ```kotlin
   repositories {
       mavenCentral()
       maven { url = uri("https://jitpack.io") }
   }
   ```

2. **Add the KLF dependency:**

   ```kotlin
   dependencies {
       implementation("com.github.GameModsBR.kotlin-logging-facade:kotlin-logging-facade:main-SNAPSHOT")
   }
   ```

   Note: Snapshots are available via JitPack with the `main-SNAPSHOT` tag, representing the latest development version.

   Other tags can be used, see all available tags at: https://github.com/GameModsBR/kotlin-logging-facade/tags

## Usage

### JVM Usage

#### Inline Logging with `KotlinInlineLogger`

On the JVM, you can use `KotlinInlineLogger` for efficient inline logging:

```kotlin
private val log = KotlinInlineLogger()

fun performAction() {
    log.info { "Action performed" }
    try {
        // Code that may throw an exception
    } catch (e: Exception) {
        log.error(e) { "An error occurred" }
    }
}
```

#### Interface-Based Logging with `KotlinLogger`

Alternatively, use `KotlinLogger` for a more flexible logging approach:

```kotlin
private lateinit var log: KotlinLogger

fun setupSLF4J(logger: org.slf4j.Logger) {
    log = KotlinLoggerSLF4J(logger)
}

fun setupJavaLogger(logger: java.util.logging.Logger) {
    log = KotlinLoggerJavaLogger(logger)
}

fun performAction() {
    log.info { "Action performed" }
    try {
        // Code that may throw an exception
    } catch (e: Exception) {
        log.error(e) { "An error occurred" }
    }
}
```

### JavaScript Usage

On JavaScript, `KotlinInlineLogger` delegates calls to `KotlinLoggerSimple`, which logs messages to the console:

```kotlin
private val log = KotlinInlineLogger()

fun performAction() {
    log.info { "Action performed" }
    try {
        // Code that may throw an exception
    } catch (e: Exception) {
        log.error(e) { "An error occurred" }
    }
}
```

## Logger Implementations

- **JVM**:
    - `KotlinInlineLogger`: Inline logging that calls SLF4J directly, resulting in efficient bytecode.
    - `KotlinLogger`: Interface-based logging that allows integration with various logging frameworks, including SLF4J (`KotlinLoggerSLF4J`) and Java Logging (`KotlinLoggerJavaLogger`).

- **JavaScript**:
    - `KotlinInlineLogger`: Delegates to `KotlinLoggerSimple`, which logs messages to the console.
    - `KotlinLoggerSimple`: A simple logger that outputs messages to the console without filtering based on log levels.

## License

KLF is licensed under the Apache License 2.0. See the [LICENSE](LICENSE) file for more details.

## Contributing

Contributions are welcome! Please fork the repository and submit pull requests. Ensure that your code adheres to the project's coding standards and includes appropriate tests. For more details, refer to the [contributing guidelines](CONTRIBUTING.md).

## Issues

For bug reports, feature requests, or general inquiries, please open an issue on the [GitHub repository](https://github.com/GameModsBR/kotlin-logging-facade/issues).

## Acknowledgments

KLF draws inspiration from existing Kotlin logging libraries, including [kotlin-inline-logger](https://github.com/michaelbull/kotlin-inline-logger) and [KmLogging](https://github.com/DiamondEdge1/KmLogging). We appreciate the work of these projects in advancing Kotlin logging solutions.
