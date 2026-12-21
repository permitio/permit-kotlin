# Contributing to the Permit Kotlin client

Start from `main` and work on a feature branch. Read the [code of conduct](CODE_OF_CONDUCT.md).
Please report suspected vulnerabilities [privately](SECURITY.md).

## Set up the build

Use JDK 25 with the checked-in Gradle wrapper. Point `JAVA_HOME` at the JDK and run the
following commands from the repository root.

```sh
./gradlew --version
./gradlew --no-daemon build
```

Run `./gradlew --no-daemon test` for tests only. Use `./gradlew ktlintCheck` to check style and
`./gradlew ktlintFormat` to apply formatting. Review the changed files before committing.

## Change the client

The JVM namespace is `org.openapitools.client`. The `apis` package builds HTTP requests,
`models` holds the wire types, and `infrastructure` implements transport and serialization.

- Keep public method names, parameter defaults and serialized property names compatible.
  Test any changed behavior with synthetic data against a local stub. Include a failure case.
- Update the [reference](docs/README.md) alongside API and model changes. The
  `.openapi-generator` directory records the original generation metadata. Review generated
  changes against the maintained implementation before replacing source files.
- Review `gradle.lockfile` and Gradle verification metadata with dependency changes.
  Confirm each new artifact and checksum before accepting it. Keep the wrapper checksum
  in `gradle/wrapper/gradle-wrapper.properties` in sync with the pinned distribution.

## Run the workflow checks

The tools under `.github/scripts` use the Node.js and pnpm versions pinned in
[package.json](package.json). The script tests also use Bash, Git and jq.
Keep the private manifest and lockfile at the root so Dependabot can open npm updates.
Upgrade the Node.js runtime and the major version of `@types/node` together. The first hook
run downloads the pinned tools.

```sh
pnpm audit --audit-level=moderate
pnpm install --frozen-lockfile --ignore-scripts
node_modules/.bin/prek install
node_modules/.bin/prek run --all-files
pnpm test
```

The [weekly security check](.github/workflows/security.yml) scans the locked Gradle packages
with OSV-Scanner, audits workflow tools and scans Git history with redaction. To reproduce the
Gradle scan on a supported host, run the following from the repository root.

```sh
export RUNNER_TEMP="$(mktemp -d)"
bash .github/scripts/install-osv.sh
bash .github/scripts/audit.sh "$RUNNER_TEMP/osv.json"
```

The audit exits with 0 for a complete clean scan, 1 for findings and 2 for an incomplete scan.
Use `node .github/scripts/slack-previews.ts` to review notifications offline. The JSON previews
are ignored by Git.

## Submit a change

Explain the behavior change, relevant test results and compatibility impact in your pull
request. A merge runs checks on `main`. The repository has no automated package publication
workflow. Use the [local checkout instructions](README.md#use-a-local-checkout) to try the
library from a consumer project.
