# Use the Permit.io Java SDK in Kotlin

> [!IMPORTANT]
> This repository is archived and read-only. In Kotlin applications, use the
> [Permit.io Java SDK](https://github.com/permitio/permit-java).

## Add the Java SDK to your application

The Java SDK works in Kotlin/JVM projects on Java 17 or later. Add it to your application's
`build.gradle.kts`:

```kotlin
repositories {
    mavenCentral()
    maven {
        url = uri("https://maven.permit.io")
        content { includeGroup("io.permit") }
    }
}

dependencies {
    implementation("io.permit:permit-java:3.0.0")
}
```

For the setup and more examples in Kotlin, see
[Check permissions from Kotlin with the Java SDK](https://docs.permit.io/sdk/kotlin/quickstart-kotlin)
in the Permit.io documentation.

## Contribute a Kotlin SDK

Permit.io has no native Kotlin SDK. If you want to build one, we welcome your contribution. Open an
issue in the [permit-java repository](https://github.com/permitio/permit-java/issues) first.

## License

[Apache 2.0](LICENSE)
