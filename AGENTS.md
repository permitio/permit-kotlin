# Kotlin client development

Use JDK 25 and the checked-in Gradle wrapper. Read [CONTRIBUTING.md](CONTRIBUTING.md) for tool
setup. The client targets Java 17.

- Run `./gradlew --no-daemon build` for the full build, `./gradlew test` for tests,
  `./gradlew ktlintCheck` for linting and `./gradlew ktlintFormat` to format Kotlin.
- Keep the public API, generated models, request paths and serialized fields compatible.
  Update `docs/` and test changed behavior using local stubs and synthetic data.
- Treat `ApiClient.accessToken` as process-wide state. Keep credentials and raw authorization
  headers out of examples, logs and test output.
- Review dependency locks and verification metadata when changing dependencies. Preserve wrapper
  validation, action pins and minimum job permissions.
- Run `.github/scripts/node_modules/.bin/prek run --all-files` and
  `pnpm --dir .github/scripts test` after changing workflows. Test notifications offline.
- Keep local IDE settings, build artifacts, dependency caches and Slack previews out of commits.
