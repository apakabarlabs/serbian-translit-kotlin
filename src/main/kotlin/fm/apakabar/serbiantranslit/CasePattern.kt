package fm.apakabar.serbiantranslit

internal enum class CasePattern {
    LOWER,
    UPPER,
    TITLE,
    MIXED,
    ;

    fun apply(text: String): String =
        when (this) {
            LOWER -> text.lowercase()
            UPPER -> text.uppercase()
            TITLE -> text.replaceFirstChar { it.uppercase() }
            MIXED -> text
        }

    companion object {
        fun detect(word: String): CasePattern {
            val cased =
                word
                    .codePoints()
                    .filter {
                        Character.isLowerCase(it) || Character.isUpperCase(it) || Character.isTitleCase(it)
                    }.toArray()
            return when {
                cased.isEmpty() -> MIXED
                cased.all(Character::isLowerCase) -> LOWER
                cased.all(Character::isUpperCase) -> UPPER
                Character.isUpperCase(word.codePointAt(0)) && cased.drop(1).all(Character::isLowerCase) -> TITLE
                else -> MIXED
            }
        }
    }
}
