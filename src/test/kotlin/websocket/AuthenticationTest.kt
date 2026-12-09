// Hand-written. This lives outside src/test/kotlin/com/massive/client, which
// scripts/generate.sh deletes on every regeneration.
package com.massive.client.websocket

import io.kotlintest.shouldBe
import io.kotlintest.specs.StringSpec
import kotlinx.serialization.json.Json

class AuthenticationTest : StringSpec() {
    private class CountingListener : DefaultMassiveWebSocketListener() {
        var authenticated = 0

        override fun onAuthenticated(client: MassiveWebSocketClient) {
            authenticated++
        }
    }

    private fun clientWith(listener: CountingListener) =
            MassiveWebSocketClient(
                    apiKey = "test",
                    feed = Feed.RealTime,
                    market = Market.Stocks,
                    listener = listener,
            )

    init {
        "auth_success calls onAuthenticated" {
            val listener = CountingListener()
            val client = clientWith(listener)

            client.parseStatusMessageForAuthenticationResult(
                    Json.parseToJsonElement(
                            """{"ev":"status","status":"auth_success","message":"authenticated"}"""
                    )
            ) shouldBe true
            listener.authenticated shouldBe 1
        }

        "other messages do not call onAuthenticated" {
            val listener = CountingListener()
            val client = clientWith(listener)

            listOf(
                            """{"ev":"status","status":"connected","message":"Connected Successfully"}""",
                            """{"ev":"status","status":"auth_failed","message":"authentication failed"}""",
                            """{"ev":"V","val":50691.66,"T":"I:DJI","t":1796834366004}""",
                    )
                    .forEach {
                        client.parseStatusMessageForAuthenticationResult(Json.parseToJsonElement(it)) shouldBe
                                false
                    }
            listener.authenticated shouldBe 0
        }
    }
}
