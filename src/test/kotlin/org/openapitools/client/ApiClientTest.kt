package org.openapitools.client

import com.squareup.moshi.JsonDataException
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import mockwebserver3.RecordedRequest
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.openapitools.client.apis.AuthenticationApi
import org.openapitools.client.apis.UsersApi
import org.openapitools.client.infrastructure.ApiClient
import org.openapitools.client.infrastructure.ClientException
import org.openapitools.client.infrastructure.RequestConfig
import org.openapitools.client.infrastructure.Serializer
import org.openapitools.client.infrastructure.ServerException
import org.openapitools.client.models.AuthnMeAPIKeyRead
import org.openapitools.client.models.AuthnMeMemberRead
import org.openapitools.client.models.AuthnMeRead
import org.openapitools.client.models.AuthnMeUserRead
import org.openapitools.client.models.UserCreate
import java.util.concurrent.TimeUnit

private const val ID = "87654321-1234-5678-9012-123456789012"

class ApiClientTest {
    private val server = MockWebServer()
    private lateinit var users: UsersApi

    @BeforeEach
    fun startServer() {
        server.start()
        users = UsersApi(server.url("/").toString())
    }

    @AfterEach
    fun stopServer() {
        ApiClient.accessToken = null
        server.close()
    }

    private fun reply(
        body: String,
        code: Int = 200,
    ) {
        server.enqueue(
            MockResponse
                .Builder()
                .code(code)
                .addHeader("Content-Type", "application/json; charset=utf-8")
                .body(body)
                .build(),
        )
    }

    private fun recorded(): RecordedRequest = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))

    @Test
    fun `user creation sends bearer auth and maps JSON fields`() {
        reply(
            """
            {"id":"$ID","key":"alice","organization_id":"$ID",
             "project_id":"$ID","environment_id":"$ID","first_name":"Alice"}
            """.trimIndent(),
            201,
        )
        ApiClient.accessToken = "fixture"
        val input = UserCreate(key = "alice", firstName = "Alice")
        val user = users.createUser("project", "env", input)
        assertEquals(ID, user.id.toString())
        assertEquals("Alice", user.firstName)
        val request = recorded()
        assertEquals("POST", request.method)
        assertEquals("/v2/facts/project/env/users", request.target)
        assertEquals("Bearer fixture", request.headers["Authorization"])
        val adapter = Serializer.moshi.adapter(UserCreate::class.java)
        assertEquals(input, adapter.fromJson(checkNotNull(request.body).utf8()))
    }

    @Test
    fun `path and query components remain separate`() {
        reply("""{"data":[],"total_count":0}""")
        val term = "a+b@example.test & other"
        val page = users.listUsers("project/one", "env?two", term, page = 2, perPage = 7)
        assertTrue(page.data.isEmpty())
        val request = recorded()
        assertEquals("/v2/facts/project%2Fone/env%3Ftwo/users", request.url.encodedPath)
        assertEquals(term, request.url.queryParameter("search"))
        assertEquals("2", request.url.queryParameter("page"))
        assertEquals("7", request.url.queryParameter("per_page"))
        assertNull(request.headers["Authorization"])
    }

    @Test
    fun `invalid path segments are rejected before any request is sent`() {
        for (id in listOf("", ".", "..")) {
            assertThrows(IllegalArgumentException::class.java) {
                users.deleteUserRequestConfig("project", "env", id)
            }
        }
        assertEquals(0, server.requestCount)
    }

    @Test
    fun `no-content delete succeeds with an empty body`() {
        server.enqueue(MockResponse.Builder().code(204).build())
        users.deleteUser("project", "env", "alice/bob")
        val request = recorded()
        assertEquals("DELETE", request.method)
        assertTrue(request.target.endsWith("/alice%2Fbob"))
    }

    @Test
    fun `error status is preserved without including the response body in the message`() {
        reply("sensitive response", 403)
        val clientError =
            assertThrows(ClientException::class.java) {
                users.getUser("project", "env", "alice")
            }
        assertEquals(403, clientError.statusCode)
        assertFalse(clientError.message.orEmpty().contains("sensitive response"))
        reply("upstream unavailable", 503)
        val serverError =
            assertThrows(ServerException::class.java) {
                users.getUser("project", "env", "alice")
            }
        assertEquals(503, serverError.statusCode)
    }

    @Test
    fun `reusing a request does not retain a previous access token`() {
        val client =
            object : ApiClient(server.url("/").toString()) {
                fun send(config: RequestConfig<Unit>) = request<Unit, Unit>(config)
            }
        val config = users.deleteUserRequestConfig("p", "e", "u")
        for (token in listOf("first", "second")) {
            ApiClient.accessToken = token
            server.enqueue(MockResponse.Builder().code(204).build())
            client.send(config)
            assertEquals("Bearer $token", recorded().headers["Authorization"])
            assertFalse(config.headers.containsKey("Authorization"))
        }
    }

    @Test
    fun `authentication response resolves all actor variants`() {
        val api = AuthenticationApi(server.url("/").toString())
        val adapter = Serializer.moshi.adapter(AuthnMeRead::class.java)
        val user =
            """
            {"actor":{"actor_type":"user","id":"$ID","key":"alice","email":"alice@example.test",
             "project_id":"$ID","org_id":"$ID","env_id":"$ID","tenant_id":"$ID",
             "is_onboarding":false}}
            """.trimIndent()
        reply(user)
        val identity = api.me()
        assertEquals("/v2/auth/me", recorded().target)
        val actor = assertInstanceOf(AuthnMeUserRead::class.java, identity.actor)
        assertEquals(false, actor.isOnboarding)
        assertEquals(identity, adapter.fromJson(adapter.toJson(identity)))

        reply(
            """
            {"actor":{"actor_type":"member","id":"$ID","email":"alice@example.test",
              "is_onboarding":false,"onboarding_step":"done"}}
            """.trimIndent(),
        )
        assertInstanceOf(AuthnMeMemberRead::class.java, api.me().actor)
        reply(
            """
            {"actor":{"actor_type":"api_key","id":"$ID","org_id":"$ID",
              "object_type":"org","owner_type":"member"}}
            """.trimIndent(),
        )
        assertInstanceOf(AuthnMeAPIKeyRead::class.java, api.me().actor)
    }

    @Test
    fun `unknown authentication actor is rejected`() {
        reply("""{"actor":{"actor_type":"other"}}""")
        val api = AuthenticationApi(server.url("/").toString())
        assertThrows(JsonDataException::class.java) { api.me() }
    }
}
