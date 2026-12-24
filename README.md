# Permit.io Kotlin client

> [!IMPORTANT]
> Use the [Permit.io Java SDK][java-sdk] in Kotlin applications. The Kotlin client in this
> repository was never released as a package.

## Use the Java SDK in Kotlin

The Java SDK checks permissions, and manages users, resources, roles and tenants. It works in
Kotlin/JVM projects on Java 17 or later. Add it to your application's `build.gradle.kts`:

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

For a complete example, see [Check permissions from Kotlin with the Java SDK][kotlin-docs].

## About this client

This repository holds the source of a Kotlin/JVM client that manages users, resources, roles and
tenants through the Permit.io v2 API. Each API class exposes synchronous methods backed by
OkHttp. Moshi converts request and response bodies to Kotlin types.

[API classes and models](docs/README.md) · [Permit API reference][api] ·
[Contributing](CONTRIBUTING.md) · [Security](SECURITY.md) · [Apache 2.0](LICENSE)

## Build and test

Install JDK 25 and make sure `JAVA_HOME` points to it. The checked-in Gradle wrapper selects
the Gradle version. The library targets Java 17 bytecode.

```sh
git clone https://github.com/permitio/permit-kotlin.git
cd permit-kotlin
./gradlew --no-daemon build
```

On Windows, use `gradlew.bat --no-daemon build`. The build checks Kotlin formatting, runs
the tests and writes a JAR to `build/libs/`. The tests require no Permit account or API key.

## Use a local checkout

This repository builds the client from source. To use it from a sibling Gradle project, add
the checkout to your application's `settings.gradle.kts`.

```kotlin
includeBuild("../permit-kotlin")
```

Declare the client in your application's `build.gradle.kts`. Gradle resolves this coordinate
from the included build. Keep Maven Central enabled for the client's dependencies.

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("org.openapitools:kotlin-client:1.0.0")
}
```

## Configure the client

The following read-only example lists the first page of users and prints the total count.
Provide `PERMIT_PROJECT_ID` and `PERMIT_ENVIRONMENT_ID` as IDs or keys, and inject an API key
with read access through `PERMIT_API_KEY`. Keep the key in a trusted backend process.

```kotlin
import org.openapitools.client.apis.UsersApi
import org.openapitools.client.infrastructure.ApiClient

private fun setting(name: String): String =
    requireNotNull(System.getenv(name)?.takeIf { it.isNotBlank() }) { "Set $name" }

fun main() {
    ApiClient.accessToken = setting("PERMIT_API_KEY")
    val users = UsersApi(basePath = "https://api.permit.io")
    val page = users.listUsers(
        projId = setting("PERMIT_PROJECT_ID"),
        envId = setting("PERMIT_ENVIRONMENT_ID"),
        page = 1,
        perPage = 10,
    )
    println("Total users: " + page.totalCount)
}
```

The client adds the `Bearer` prefix to the raw access token. Set the base URL explicitly
before making a request. The generated default is `http://localhost` unless the JVM property
`org.openapitools.client.baseUrl` overrides it. Paths already include `/v2`.

**The access token is shared across API instances.** Configure it once at startup for
single-credential applications. For concurrent clients with different keys, leave the shared
token unset. Pass each API instance a dedicated `OkHttpClient` whose interceptor attaches the
appropriate authorization header only for the intended HTTPS host.

## Find the right API

| Task | API | Related types |
| --- | --- | --- |
| Look up or create users | [UsersApi](docs/UsersApi.md) | [UserRead](docs/UserRead.md) |
| Manage tenants | [TenantsApi](docs/TenantsApi.md) | [TenantRead](docs/TenantRead.md) |
| Define resources | [ResourcesApi](docs/ResourcesApi.md) | [ResourceRead](docs/ResourceRead.md) |
| Inspect roles | [RolesApi](docs/RolesApi.md) | [RoleRead](docs/RoleRead.md) |

Use the [reference index](docs/README.md) for all operation signatures and model properties.
The checked-in client reflects an OpenAPI snapshot. Check the [live API reference][api] when
an endpoint or parameter differs from your Permit environment.

## Handle failures

- HTTP 4xx responses raise `ClientException`. Check `statusCode` and verify the key, project,
  environment and request parameters.
- HTTP 5xx responses raise `ServerException`. Network failures can raise `IOException`.
  Confirm the outcome of a write before retrying it.
- For status and headers, use the corresponding `WithHttpInfo` method, such as
  `listUsersWithHttpInfo`. Keep credentials and response bodies out of application logs.

Report reproducible bugs in [GitHub issues][issues]. Report vulnerabilities
[privately](SECURITY.md). Participants follow the [code of conduct](CODE_OF_CONDUCT.md).

[api]: https://api.permit.io/v2/redoc
[issues]: https://github.com/permitio/permit-kotlin/issues
[java-sdk]: https://github.com/permitio/permit-java
[kotlin-docs]: https://docs.permit.io/sdk/kotlin/quickstart-kotlin
