package fm.apakabar.serbiantranslit

internal object Protection {
    private const val STOP = """\s\p{Z}\u0085\u001c-\u001f<>"""
    private val markers = listOf("://", "www.", "@", "#")
    private val tokens =
        Regex(
            """[a-zA-Z][a-zA-Z0-9+.-]*://[^$STOP]+""" +
                """|www\.[^$STOP]+""" +
                """|[^$STOP@]+@[^$STOP@]+\.[^$STOP@]+""" +
                "|[#@][^$STOP#@]+",
        )
    private val quotes = Regex("""„[^„”“]*?[”“"]|«[^«»]*?»|“[^“”]*?”|"[^"]*?"""")

    fun mask(text: String): String {
        val masked = text.toCharArray()
        if (markers.any(text::contains)) {
            hide(tokens, text, masked)
        }
        hide(quotes, masked.concatToString(), masked)
        return masked.concatToString()
    }

    private fun hide(
        pattern: Regex,
        input: String,
        masked: CharArray,
    ) {
        pattern.findAll(input).forEach {
            masked.fill(' ', it.range.first, it.range.last + 1)
        }
    }
}
