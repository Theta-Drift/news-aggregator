package io.github.luchiancode.news_aggregator.providers.freenewsapi

import io.github.luchiancode.news_aggregator.aggregator.SourceArticle
import io.github.luchiancode.news_aggregator.providers.ArticleProvider
import java.time.Duration
import org.slf4j.LoggerFactory
import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Component

@Component
internal class FreeNewsApiFacade(
    private val client: FreeNewsApiClient,
    private val redis: StringRedisTemplate,
) : ArticleProvider {
    private val logger = LoggerFactory.getLogger(javaClass)

    override val name = "freenewsapi"

    override fun getLatestArticles(): List<SourceArticle> =
        client.getLatestIds()
            .distinct()
            .filterNot { redis.hasKey(cacheKey(it)) == true }
            .mapNotNull(::fetchArticle)

    private fun fetchArticle(uuid: String): SourceArticle? {
        Thread.sleep(2_000)

        return try {
            client.getDetails(uuid)?.toSourceArticle(name)?.also {
                redis.opsForValue().set(cacheKey(uuid), "", Duration.ofHours(24))
            }
        } catch (_: Exception) {
            logger.warn("Article {} fetch failed", uuid)
            null
        }
    }

    private fun cacheKey(uuid: String) = "news-aggregator:$name:$uuid"
}
