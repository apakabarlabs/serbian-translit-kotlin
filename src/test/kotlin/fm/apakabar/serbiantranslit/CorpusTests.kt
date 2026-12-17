package fm.apakabar.serbiantranslit

import com.charleskorn.kaml.Yaml
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@Serializable
private data class Corpus(
    val tests: List<Section>,
    val speech: List<Example>,
)

@Serializable
private data class Section(
    val section: String,
    val source: String,
    val target: String,
    val cases: List<Example>,
)

@Serializable
private data class Example(
    val text: String,
    val want: String,
)

class CorpusTests {
    private val routes =
        mapOf(
            ("srp-latn" to "srp-cyrl") to SRP::toCyr,
            ("srp-cyrl" to "srp-latn") to SRP::toLat,
            ("cnr-latn" to "cnr-cyrl") to CNR::toCyr,
            ("cnr-cyrl" to "cnr-latn") to CNR::toLat,
        )

    private val corpus = Yaml.decodeFromString(serializer<Corpus>(), resource("tests.yaml").decodeToString())

    @TestFactory
    fun serbianSpeech(): List<DynamicTest> =
        corpus.speech.mapIndexed { index, example ->
            DynamicTest.dynamicTest("Serbian speech #${index + 1}") {
                assertEquals(example.want, SRP.toLatForSpeech(example.text), example.text)
            }
        }

    @TestFactory
    fun conversions(): List<DynamicTest> {
        assertEquals(routes.keys, corpus.tests.map { it.source to it.target }.toSet())
        return corpus.tests.flatMap { section ->
            val convert = routes.getValue(section.source to section.target)
            assertTrue(section.cases.isNotEmpty(), section.section)
            section.cases.mapIndexed { index, example ->
                DynamicTest.dynamicTest("${section.section} #${index + 1}") {
                    assertEquals(example.want, convert(example.text), example.text)
                }
            }
        }
    }

    @Test
    fun supplementaryUppercaseLetterPreservesMixedCase() {
        assertEquals("a𝐀a", SRP.toCyr("a𝐀a"))
    }

    @Test
    fun emptyInput() {
        routes.values.forEach { assertEquals("", it("")) }
    }
}
