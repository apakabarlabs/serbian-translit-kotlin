# Serbian Translit for Kotlin

[![Tests](https://github.com/apakabarlabs/serbian-translit-kotlin/actions/workflows/tests.yml/badge.svg)](https://github.com/apakabarlabs/serbian-translit-kotlin/actions/workflows/tests.yml)
[![Documentation](https://github.com/apakabarlabs/serbian-translit-kotlin/actions/workflows/documentation.yml/badge.svg)](https://apakabarlabs.github.io/serbian-translit-kotlin/)

Convert Serbian and Montenegrin text between Cyrillic and Latin on the JVM.
Conversion runs offline.

## Install

The library targets JVM 17.

Every version is published to GitHub Packages. Maven Central gets the latest version once
a month, so a new version may not be there yet.

In `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://maven.pkg.github.com/apakabarlabs/serbian-translit-kotlin") {
            credentials {
                username = providers.gradleProperty("gpr.user")
                    .orElse(providers.environmentVariable("GITHUB_ACTOR")).orNull
                password = providers.gradleProperty("gpr.key")
                    .orElse(providers.environmentVariable("GITHUB_TOKEN")).orNull
            }
            content { includeModule("fm.apakabar", "serbian-translit-kotlin") }
        }
    }
}
```

In the module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("fm.apakabar:serbian-translit-kotlin:0.5.0")
}
```

GitHub Packages asks for a token even for a public package:

- On your machine, create a
  [personal access token (classic)](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/managing-your-personal-access-tokens)
  with the `read:packages` scope, and set `gpr.user` to your GitHub login and `gpr.key` to
  the token in `~/.gradle/gradle.properties`.
- In GitHub Actions, give the job `packages: read` and pass `${{ github.token }}` to the
  Gradle step as `GITHUB_TOKEN`.

A version that is on Maven Central needs only `mavenCentral()` and no token.

## Convert text

```kotlin
import fm.apakabar.serbiantranslit.CNR
import fm.apakabar.serbiantranslit.SRP

check(SRP.toCyr("Njujork") == "Њујорк")
check(SRP.toLat("ЉУБАВ") == "LJUBAV")
check(CNR.toCyr("śever") == "с́евер")
check(CNR.toLat("З́еница") == "Źenica")
```

## Speech comparison (0.5.0 and later)

Use `SRP.toLatForSpeech("Каже „Ћао!”")` to get `Kaže „Ćao!”` for comparison
with a Latin-script transcript. This converts Serbian Cyrillic throughout
the text, including links, email addresses, hashtags, mentions and mixed-case
words. Keep the original for display and for opening links.

## Standard conversion

- Both converters handle `lj`, `nj` and `dž` before single letters.
  Word case determines whether `Њ` becomes `Nj` or `NJ`.
- Use `đ` for `ђ`. The converter also accepts `ð`, while `dj` becomes `дј`.
- Montenegrin adds `ś` and `ź`. In Cyrillic these are `с` and `з` followed by a combining acute accent.
- Input is normalized to NFC. URLs, email addresses, hashtags and mentions
  keep their script. The converter then protects paired quotes. A closing
  quote attached to a URL counts as part of the URL and cannot close a pair.
- Words like `iPhone` keep their mixed case. Two-letter combinations such as `lJ` still convert.
  Words containing `w`, `x`, `y` or `q` stay in Latin.
- Uppercase Roman numerals of two or more letters keep their spelling.
  The words `MI`, `LI`, `VI` and `CI` convert to Cyrillic.

## Differences from Swift

Kotlin exposes `SRP` and `CNR` as objects with the same calls as the
[Swift port](https://github.com/apakabarlabs/serbian-translit-swift).
The JVM implementation counts Unicode code points for the mixed-case length
check. Swift counts grapheme clusters, so combining marks can affect that check.

## Tests

Run `make install-tools` with Go and Python installed, then `make test`
with network access. The suite runs the
[shared examples](https://github.com/apakabarlabs/serbian-translit-python/blob/main/tests/tests.yaml)
and compares both the examples and the
[conversion rules](https://github.com/apakabarlabs/serbian-translit-python/blob/main/serbian_translit/data/rules.yaml)
byte for byte with the Python repository.

## Publishing

Every version is published to GitHub Packages by the [Release workflow](https://github.com/apakabarlabs/serbian-translit-kotlin/actions/workflows/release.yml).
Once a month the [Maven Central workflow](https://github.com/apakabarlabs/serbian-translit-kotlin/actions/workflows/maven-central.yml)
publishes a released version there, built from its tag.

## Lines of code

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/apakabarlabs/serbian-translit-kotlin/main/.github/loc-history-dark.svg">
  <img alt="Lines of code over time" src="https://raw.githubusercontent.com/apakabarlabs/serbian-translit-kotlin/main/.github/loc-history-light.svg">
</picture>
