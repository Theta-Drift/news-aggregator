package io.github.luchiancode.news_aggregator.providers.freenewsapi

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body
import tools.jackson.databind.JsonNode

@Component
internal class FreeNewsApiClient(
    builder: RestClient.Builder,
    @Value("\${ARTICLE_SOURCE_API_KEY:}") apiKey: String,
) {
    companion object {
        private val TOPICS = listOf("business", "finance", "economy", "energy", "technology", "world")
    }

    private var topicIndex = 0

    private val restClient: RestClient = builder.baseUrl("https://api.freenewsapi.io/v1")
        .defaultHeaders { if (apiKey.isNotBlank()) it.set("x-api-key", apiKey) }
        .build()

    fun getLatestIds(): List<String> {
        val topic = TOPICS[topicIndex]
        topicIndex = (topicIndex + 1) % TOPICS.size

        return restClient.get()
            .uri {
                it.path("/news")
                    .queryParam("language", "en")
                    .queryParam("country", "US")
                    .queryParam("topic", topic)
                    .queryParam("order_by", "recent")
                    .queryParam("offset", 0)
                    .build()
            }
            .retrieve()
            .body<JsonNode>()
            ?.path("data")
            ?.values()
            ?.map { it.path("uuid").asString() }
            .orEmpty()
    }

    fun getDetails(uuid: String): FreeNewsApiDetailsDto? =
        restClient.get()
            .uri { it.path("/details").queryParam("uuid", uuid).build() }
            .retrieve()
            .body<FreeNewsApiDetailsResponseDto>()
            ?.data
}
