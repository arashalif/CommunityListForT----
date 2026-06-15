package arash.aghelifar.tandem.community.data.remote

import kotlinx.coroutines.test.runTest
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class CommunityApiTest {

    @Test
    fun getCommunityMembersShouldRequestPageAndParseDto() = runTest {
        val server = MockWebServer()
        server.start()

        try {
            server.enqueue(
                MockResponse()
                    .setResponseCode(200)
                    .setHeader("Content-Type", "application/json")
                    .setBody(
                        """
                        {
                          "response": [
                            {
                              "id": 1,
                              "firstName": "Arash",
                              "topic": "English practice",
                              "pictureUrl": "https://example.com/avatar.jpg",
                              "natives": ["fa"],
                              "learns": ["en", "de"],
                              "referenceCnt": 4
                            }
                          ],
                          "errorCode": null,
                          "type": "success"
                        }
                        """.trimIndent()
                    )
            )

            val api = Retrofit.Builder()
                .baseUrl(server.url("/"))
                .addConverterFactory(
                    json.asConverterFactory("application/json".toMediaType())
                )
                .build()
                .create(CommunityApi::class.java)

            val result = api.getCommunityMembers(page = 1)
            val request = server.takeRequest()

            assertEquals("/api/community_1.json", request.path)
            assertEquals("success", result.type)
            assertEquals(null, result.errorCode)
            assertEquals(1, result.response.size)

            val member = result.response.first()
            assertEquals(1L, member.id)
            assertEquals("Arash", member.firstName)
            assertEquals("English practice", member.topic)
            assertEquals("https://example.com/avatar.jpg", member.pictureUrl)
            assertEquals(listOf("fa"), member.natives)
            assertEquals(listOf("en", "de"), member.learns)
            assertEquals(4, member.referenceCnt)
        } finally {
            server.shutdown()
        }
    }

    private companion object {
        @OptIn(ExperimentalSerializationApi::class)
        val json = Json {
            ignoreUnknownKeys = true
            explicitNulls = false
        }
    }
}
