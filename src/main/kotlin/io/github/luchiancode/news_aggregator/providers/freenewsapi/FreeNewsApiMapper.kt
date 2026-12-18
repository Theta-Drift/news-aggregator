package io.github.luchiancode.news_aggregator.providers.freenewsapi

import io.github.luchiancode.news_aggregator.aggregator.SourceArticle

internal fun FreeNewsApiDetailsDto.toSourceArticle(source: String) = SourceArticle(
    source = source,
    id = uuid,
    title = title,
    publishedAt = publishedAt,
    body = body,
    publisher = publisher,
    originalUrl = originalUrl,
    thumbnail = thumbnail,
)
