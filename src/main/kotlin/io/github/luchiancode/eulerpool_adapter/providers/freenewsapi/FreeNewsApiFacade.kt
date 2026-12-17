package io.github.luchiancode.eulerpool_adapter.providers.freenewsapi

import io.github.luchiancode.eulerpool_adapter.aggregator.SourceArticle
import io.github.luchiancode.eulerpool_adapter.providers.ArticleProvider
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
internal class FreeNewsApiFacade(
    private val client: FreeNewsApiClient,
) : ArticleProvider {
    private val logger = LoggerFactory.getLogger(javaClass)

    override val name = "freenewsapi"

    // TODO: keep the fetched ids in cache
    override fun getLatestArticles(): List<SourceArticle> =
        client.getLatestIds()
            .distinct()
            .mapNotNull(::fetchArticle)

    private fun fetchArticle(uuid: String): SourceArticle? {
        Thread.sleep(2_000)

        return try {
            client.getDetails(uuid)?.toSourceArticle(name)
        } catch (e: Exception) {
            logger.warn("Article {} fetch failed: {}", uuid, e.message)
            null
        }
    }
}
