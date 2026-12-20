# Changelog

## 0.5.0

### Added

- Use `SRP.toLatForSpeech(text)` to compare Serbian text with a Latin-script
  transcript. It converts Cyrillic even in quotes, links and mixed-case words.
  `SRP.toLat` is unchanged: it still leaves Cyrillic as written in quotes, links, email
  addresses, hashtags, mentions and mixed-case words. Upgrading needs no code changes.

## 0.4.0

### Added

- Convert Serbian and Montenegrin text between Latin and Cyrillic on the JVM
  with `SRP.toCyr`, `SRP.toLat`, `CNR.toCyr` and `CNR.toLat`.
  The first Kotlin release uses the same rules as the 0.4 series for Python and Swift.
