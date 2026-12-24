# Contributing

This repository is archived and read-only, so it takes no issues and no pull requests. To contribute
a Kotlin SDK, see the [README](README.md#contribute-a-kotlin-sdk). The steps below build and check the
code as it is.

## Set up the build

Use JDK 25 with the checked-in Gradle wrapper. Point `JAVA_HOME` at the JDK and run the
following commands from the repository root.

```sh
./gradlew --version
./gradlew --no-daemon build
```

Run `./gradlew --no-daemon test` for tests only. Use `./gradlew ktlintCheck` to check style and
`./gradlew ktlintFormat` to apply formatting.
