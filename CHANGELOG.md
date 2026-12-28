Gradle MaryTTS Component Plugin
===============================

[Unreleased]
------------

### Changed

- [all changes since v0.4.0]

[v0.4.0] - 2026-12-28
---------------------

### Removed

- Support for Gradle v7.3 and older

### Fixed

- Setting `marytts.version` had no effect on the `marytts-runtime` dependency
- Compatibility with Gradle configuration cache

### Changed

- **Breaking:** `marytts.version` and `marytts.component.*` now use the Gradle Provider API.
  Assignments in the DSL are unaffected, but reading a value now requires `.get()`, e.g., `marytts.component.name.get()`.

  Note that string interpolation such as `"${marytts.component.name}"` does not fail, but silently yields `property 'name'`, which would cause downstream errors.
- [all changes since v0.3.4]

[v0.3.4] - 2026-12-23
---------------------

### Added

- Actions dependency locking
- Dependency verification
- Dependency version locking
- Building under Java 21

### Removed

- Building under Java 8 and 11

### Fixed

- Gradle deprecations

### Changed

- Build with Gradle v8.14.9
- Upgraded GitHub Actions
- Upgraded dependencies
- Upgraded plugins
- Switched to JVM Test Suite plugin
- [all changes since v0.3.3]

[v0.3.3] - 2025-01-26
---------------------

### Changed

- Upgraded JTok to v1.9.4, resolving it from Maven Central
- [all changes since v0.3.2]

[v0.3.2] - 2024-02-16
---------------------

### Fixed

- Replaced dead repo for JTok dependency

### Changed

- Build with Gradle v7.6.4
- Upgraded GitHub actions
- Upgraded dependencies
- Upgraded plugins
- [all changes since v0.3.1]

[v0.3.1] - 2023-01-22
---------------------

### Added

- Group to all tasks

### Fixed

- Downstream failures when wrong template unpacking configuration produced `null` source files
- Failures in generated integration tests, when non-namespaced `name` property is loaded from other MaryConfigs

### Changed

- [all changes since v0.3.0]

[v0.3.0] - 2022-11-23
---------------------

### Added

- Testing on Java 8, 11, 17

### Removed

- Runtime Groovy dependency
- Reliance on Bintray/JCenter

### Changed

- Build with Gradle v7.5.1
- Upgraded plugins, dependencies
- Migrated from Travis CI to GitHub Actions
- Upgraded MaryTTS to v5.2.1
- Updated documentation
- Migrated publishing from OJO to OSSRH
- [all changes since v0.2.2]

[v0.2.2] - 2020-06-26
---------------------

### Adding

- Publishing POM metadata

### Changed

- Build with Gradle v6.4
- Use Groovy templating to generate sources
- [all changes since v0.2.1]

[v0.2.1] - 2020-04-15
---------------------

### Added

- Also test against legacy Gradle v5.1

### Changed

- Document plugin behavior
- Set default compatibility to Java 8
- [all changes since v0.2]

[v0.2] - 2020-04-10
-------------------

### Changed

- Test on OpenJDK 8 through 13
- Build with Gradle v6.3
- Update dependencies
- [all changes since v0.1]

[v0.1] - 2018-07-30
-------------------

Initial release

[Unreleased]: https://github.com/marytts/gradle-marytts-component-plugin
[all changes since v0.4.0]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.4.0...HEAD
[v0.4.0]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.4.0
[all changes since v0.3.4]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.3.4...v0.4.0
[v0.3.4]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.3.4
[all changes since v0.3.3]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.3.3...v0.3.4
[v0.3.3]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.3.3
[all changes since v0.3.2]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.3.2...v0.3.3
[v0.3.2]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.3.2
[all changes since v0.3.1]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.3.1...v0.3.2
[v0.3.1]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.3.1
[all changes since v0.3.0]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.3.0...v0.3.1
[v0.3.0]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.3.0
[all changes since v0.2.2]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.2.2...v0.3.0
[v0.2.2]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.2.2
[all changes since v0.2.1]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.2.1...v0.2.2
[v0.2.1]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.2.1
[all changes since v0.2]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.2.1...v0.2
[v0.2]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.2
[all changes since v0.1]: https://github.com/marytts/gradle-marytts-component-plugin/compare/v0.1...v0.2
[v0.1]: https://github.com/marytts/gradle-marytts-component-plugin/releases/tag/v0.1
