// Hand-written. This lives outside src/test/kotlin/com/massive/client, which
// scripts/generate.sh deletes on every regeneration.
package com.massive.client.websocket

import io.kotlintest.shouldBe
import io.kotlintest.specs.StringSpec
import kotlinx.serialization.json.Json

class IndicesFeedsTest : StringSpec() {
    private val feedMarkets =
            mapOf(
                    Market.IndicesCboeMain to "indices/cboe-main",
                    Market.IndicesCboeCGI to "indices/cboe-cgi",
                    Market.IndicesCboeFTSE to "indices/cboe-ftse",
                    Market.IndicesCboeMSCI to "indices/cboe-msci",
                    Market.IndicesCboeCCCY to "indices/cboe-cccy",
                    Market.IndicesCboeINAV to "indices/cboe-inav",
                    Market.IndicesCboeMorningstar to "indices/cboe-mstar",
                    Market.IndicesNasdaqGIDS to "indices/nasdaq-gids",
                    Market.IndicesCMEDowJones to "indices/cme-dow-jones",
            )

    // frames captured from wss://business.massive.com/indices/cme-dow-jones
    private val frames =
            Json.parseToJsonElement(
                    """[{"ev":"V","val":50691.66,"T":"I:DJI","t":1796834366004},""" +
                            """{"ev":"A","sym":"I:DJI","o":50690.53,"c":50690.53,"h":50690.53,"l":50690.53,"s":1796834363000,"e":1796834364000}]"""
            )

    init {
        "each indices feed market has its feed path" {
            feedMarkets.forEach { (market, path) -> market.market shouldBe path }
        }

        "each indices feed market parses value and aggregate messages" {
            feedMarkets.keys.forEach { market ->
                val client =
                        MassiveWebSocketClient(
                                apiKey = "test",
                                feed = Feed.BusinessFeed,
                                market = market,
                                listener = DefaultMassiveWebSocketListener(),
                        )

                client.processFrameJson(market, Feed.BusinessFeed, frames) shouldBe
                        listOf(
                                MassiveWebSocketMessage.IndicesMessage.Value(
                                        eventType = "V",
                                        value = 50691.66,
                                        ticker = "I:DJI",
                                        exchangeTimestampMillis = 1796834366004,
                                ),
                                MassiveWebSocketMessage.IndicesMessage.Aggregate(
                                        eventType = "A",
                                        ticker = "I:DJI",
                                        openPrice = 50690.53,
                                        closePrice = 50690.53,
                                        highPrice = 50690.53,
                                        lowPrice = 50690.53,
                                        startTimestampMillis = 1796834363000,
                                        endTimestampMillis = 1796834364000,
                                ),
                        )
            }
        }
    }
}
