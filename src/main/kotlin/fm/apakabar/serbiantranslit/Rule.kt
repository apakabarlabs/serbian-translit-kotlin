package fm.apakabar.serbiantranslit

import java.text.Normalizer

internal class Rule(
    private val data: RuleData,
) {
    private val words = Regex("[\\p{L}\\p{N}_" + Regex.escape(data.extrasInWord) + "]+")
    private val letters = LetterMap(data)

    fun apply(text: String): String {
        val input = Normalizer.normalize(text, Normalizer.Form.NFC)
        return buildString {
            var start = 0
            words.findAll(Protection.mask(input)).forEach { match ->
                append(input, start, match.range.first)
                append(convert(match.value))
                start = match.range.last + 1
            }
            append(input, start, input.length)
        }
    }

    fun forSpeech(text: String): String {
        val input = Normalizer.normalize(text, Normalizer.Form.NFC)
        val latin =
            words.replace(input) { match ->
                val uppercase = CasePattern.detect(match.value) == CasePattern.UPPER
                val decomposed = Normalizer.normalize(match.value, Normalizer.Form.NFD)
                buildString {
                    decomposed.forEach { append(letters.forSpeech(it, uppercase)) }
                }
            }
        return Normalizer.normalize(latin, Normalizer.Form.NFC)
    }

    private fun convert(word: String): String {
        if (word.none(Char::isLetter) || word.any { it in data.nonNativeLetters } || isRoman(word)) {
            return word
        }
        val normalized = letters.normalize(word)
        val pattern = CasePattern.detect(normalized)
        return if (pattern == CasePattern.MIXED && normalized.codePointCount(0, normalized.length) > MIXED_LIMIT) {
            normalized
        } else {
            pattern.apply(letters.convert(normalized.lowercase()))
        }
    }

    private fun isRoman(word: String): Boolean =
        word.length >= MIN_ROMAN_LENGTH && word !in data.neverRoman && ROMAN.matches(word)

    private companion object {
        const val MIXED_LIMIT = 2
        const val MIN_ROMAN_LENGTH = 2
        val ROMAN = Regex("M{0,3}(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})")
    }
}
