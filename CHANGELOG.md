# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [2.1.0] - 2026-12-31

### Added

- Publishing to Nexus and GitHub Packages.
- README with use cases.
- Unit tests for the JVM and JS loggers.

### Changed

- Kotlin 2.3.0, SLF4J 2.0.20 and Gradle 9.9.4. The library still targets Java 8.

### Fixed

- JS: `KotlinLoggerSimple` now prints the message and the throwable.

## [2.0.0] - 2025-03-07

### Added

- `isEnabled` and `ifEnabled`.
- `warn` and `error` helpers are now part of the API.

### Changed

- **Breaking:** lambdas are no longer `crossinline`, so they can call suspend functions.

### Removed

- **Breaking:** the compatibility file added in 1.1.0.

## [1.1.0] - 2025-03-07

### Added

- Compatibility helpers for an easier migration from KmLog and InlineLogger.

## [1.0.4] - 2025-03-07

### Changed

- Module renamed from `library` to `kotlin-logging-facade`.

## [1.0.3] - 2025-03-07

### Removed

- Maven Central publishing plugin.

### Fixed

- Build on Java 8.

## [1.0.2] - 2025-03-07

### Fixed

- Build issues in the JVM `KotlinLoggerFactory`.

## [1.0.1] - 2025-03-07

### Changed

- Group is now `games.polyclub.lib`.

### Removed

- Android references.

## [1.0.0] - 2025-03-07

### Added

- `KotlinLogger` and `KotlinInlineLogger`, with the `KotlinInlineLogger()` constructor.
- SLF4J, `java.util.logging` and JS implementations.

[Unreleased]: https://github.com/PolyClub/kotlin-logging-facade/compare/616c109c5c1048e860b12fa69c10d969f56d7c12...main
[2.1.0]: https://github.com/PolyClub/kotlin-logging-facade/compare/v2.0.0...616c109c5c1048e860b12fa69c10d969f56d7c12
[2.0.0]: https://github.com/PolyClub/kotlin-logging-facade/compare/v1.1.0...v2.0.0
[1.1.0]: https://github.com/PolyClub/kotlin-logging-facade/compare/v1.0.4...v1.1.0
[1.0.4]: https://github.com/PolyClub/kotlin-logging-facade/compare/v1.0.3...v1.0.4
[1.0.3]: https://github.com/PolyClub/kotlin-logging-facade/compare/v1.0.2...v1.0.3
[1.0.2]: https://github.com/PolyClub/kotlin-logging-facade/compare/v1.0.1...v1.0.2
[1.0.1]: https://github.com/PolyClub/kotlin-logging-facade/compare/v1.0.0...v1.0.1
[1.0.0]: https://github.com/PolyClub/kotlin-logging-facade/commits/v1.0.0
