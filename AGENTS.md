# AGENTS.md

Kotlin Multiplatform logging facade for the JVM and JS.

## Changelog

[CHANGELOG.md](CHANGELOG.md) follows [Keep a Changelog 1.1.0](https://keepachangelog.com/en/1.1.0/). It is written in English.

### In every pull request

- If the change matters to someone who uses the library, add a line under `## [Unreleased]`, in the same pull request.
- Skip it for changes that users do not notice, such as CI, tests, formatting and internal refactoring.
- Use only these sections, in this order, and only the ones you need: `Added`, `Changed`, `Deprecated`, `Removed`, `Fixed`, `Security`.
- Say what changed for the user, in one short sentence. Do not paste commit messages.
- Start a breaking change with `**Breaking:**` and say what to use instead.
- Do not edit released versions, except to fix a mistake.

### When releasing a version

1. Compare `git log --first-parent <last version>..main` with `## [Unreleased]` and add what is missing.
2. Pick the number with [Semantic Versioning](https://semver.org/). It must match the version published to Nexus.
3. Move the entries to a new section below `## [Unreleased]`: `## [1.2.3] - YYYY-MM-DD`. Newest version first.
4. Update the links at the end of the file: `[Unreleased]` compares the new version with `main`, and the new version is compared with the previous one.
5. Suggest the tag, but only create or push it after a maintainer approves. Tags are the version with a `v` prefix, such as `v2.1.0`.
