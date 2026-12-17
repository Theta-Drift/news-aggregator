package io.github.luchiancode.eulerpool_adapter.providers.freenewsapi

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant

internal data class FreeNewsApiDetailsResponseDto(
    val data: FreeNewsApiDetailsDto? = null,
)

internal data class FreeNewsApiDetailsDto(
    val uuid: String,
    val title: String,
    val thumbnail: String? = null,
    val publisher: String? = null,
    @param:JsonProperty("published_at") val publishedAt: Instant,
    @param:JsonProperty("original_url") val originalUrl: String? = null,
    val body: String? = null,
)
