package io.github.luchiancode.eulerpool_adapter.providers.freenewsapi

import io.github.luchiancode.eulerpool_adapter.aggregator.SourceArticle

internal fun FreeNewsApiDetailsDto.toSourceArticle(source: String) = SourceArticle(
    source = source,
    externalId = uuid,
    title = title,
    publishedAt = publishedAt,
    body = body,
    publisher = publisher,
    originalUrl = originalUrl,
    thumbnail = thumbnail,
)
