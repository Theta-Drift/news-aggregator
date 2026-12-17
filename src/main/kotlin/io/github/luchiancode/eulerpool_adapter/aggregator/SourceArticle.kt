package io.github.luchiancode.eulerpool_adapter.aggregator

import java.time.Instant

data class SourceArticle(
    val source: String,
    val externalId: String,
    val title: String,
    val publishedAt: Instant,
    val body: String? = null,
    val publisher: String? = null,
    val originalUrl: String? = null,
    val thumbnail: String? = null,
)
