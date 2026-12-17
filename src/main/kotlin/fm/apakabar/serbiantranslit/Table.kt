package fm.apakabar.serbiantranslit

import com.charleskorn.kaml.Yaml
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer

@Serializable
internal data class RuleData(
    val source: String,
    val target: String,
    val digraphs: Map<String, String>,
    val singles: Map<String, String>,
    @SerialName("pre_char") val preChar: Map<String, String> = emptyMap(),
    @SerialName("extras_in_word") val extrasInWord: String,
    @SerialName("non_native_letters") val nonNativeLetters: String,
    @SerialName("never_roman") val neverRoman: Set<String> = emptySet(),
)

@Serializable
private data class RulesFile(
    val rules: List<RuleData>,
)

internal object Table {
    private val rules =
        checkNotNull(Table::class.java.getResourceAsStream("/fm/apakabar/serbiantranslit/rules.yaml")) {
            "Missing bundled transliteration rules"
        }.bufferedReader()
            .use { reader ->
                Yaml.decodeFromString(serializer<RulesFile>(), reader.readText()).rules
            }.associateBy({ it.source to it.target }, ::Rule)

    class Directions(
        language: String,
    ) {
        val toCyr = rules.getValue("$language-latn" to "$language-cyrl")
        val toLat = rules.getValue("$language-cyrl" to "$language-latn")
    }

    val serbian = Directions("srp")
    val montenegrin = Directions("cnr")
}
