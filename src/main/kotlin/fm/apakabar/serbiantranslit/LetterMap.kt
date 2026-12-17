package fm.apakabar.serbiantranslit

internal class LetterMap(
    data: RuleData,
) {
    private val substitutions = data.preChar.mapKeys { it.key.single() }
    private val mapping = data.singles + data.digraphs.mapKeys { it.key.lowercase() }
    private val sequences =
        Regex(mapping.keys.sortedByDescending { it.length }.joinToString("|", transform = Regex::escape))

    fun normalize(word: String): String =
        if (substitutions.isEmpty()) {
            word
        } else {
            buildString {
                word.forEach { append(substitutions[it] ?: it.toString()) }
            }
        }

    fun forSpeech(
        char: Char,
        uppercase: Boolean,
    ): String {
        val latin = mapping[char.lowercase()] ?: return char.toString()
        return when {
            !char.isUpperCase() -> latin
            uppercase -> latin.uppercase()
            else -> CasePattern.TITLE.apply(latin)
        }
    }

    fun convert(word: String): String = sequences.replace(word) { mapping.getValue(it.value) }
}
