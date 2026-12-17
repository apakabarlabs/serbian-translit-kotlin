package fm.apakabar.serbiantranslit

object SRP {
    fun toCyr(text: String): String = Table.serbian.toCyr.apply(text)

    fun toLat(text: String): String = Table.serbian.toLat.apply(text)

    fun toLatForSpeech(text: String): String = Table.serbian.toLat.forSpeech(text)
}

object CNR {
    fun toCyr(text: String): String = Table.montenegrin.toCyr.apply(text)

    fun toLat(text: String): String = Table.montenegrin.toLat.apply(text)
}
