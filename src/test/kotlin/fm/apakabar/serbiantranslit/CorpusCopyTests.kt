package fm.apakabar.serbiantranslit

import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.TestFactory
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

internal fun resource(name: String): ByteArray =
    checkNotNull(CorpusCopyTests::class.java.getResourceAsStream("/fm/apakabar/serbiantranslit/$name")) {
        "Missing shared file $name"
    }.use { it.readBytes() }

class CorpusCopyTests {
    @TestFactory
    fun matchesLeadingPort(): List<DynamicTest> =
        listOf("serbian_translit/data/rules.yaml", "tests/tests.yaml").map { path ->
            DynamicTest.dynamicTest(path) {
                val request = HttpRequest.newBuilder(URI.create("$BASE/$path")).timeout(TIMEOUT).build()
                val response = client.send(request, HttpResponse.BodyHandlers.ofByteArray())
                assertEquals(OK, response.statusCode(), path)
                assertContentEquals(response.body(), resource(path.substringAfterLast('/')), path)
            }
        }

    private companion object {
        const val BASE = "https://raw.githubusercontent.com/apakabarlabs/serbian-translit-python/main"
        const val OK = 200
        val TIMEOUT: Duration = Duration.ofSeconds(15)
        val client: HttpClient = HttpClient.newBuilder().connectTimeout(TIMEOUT).build()
    }
}
