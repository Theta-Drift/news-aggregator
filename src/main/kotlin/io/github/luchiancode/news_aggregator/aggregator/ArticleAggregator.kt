package io.github.luchiancode.news_aggregator.aggregator

import io.github.luchiancode.news_aggregator.providers.ArticleProvider
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class ArticleAggregator(private val providers: List<ArticleProvider>) {
    private val logger = LoggerFactory.getLogger(javaClass)

    fun getLatestArticles(): List<SourceArticle> {
        val results = providers.map { provider ->
            runCatching { provider.getLatestArticles() }
                .onFailure { logger.warn("Article provider {} failed: {}", provider.name, it.message) }
        }
        
        if (results.isNotEmpty() && results.all { it.isFailure }) results.first().getOrThrow()

        return results.flatMap { it.getOrDefault(emptyList()) }
            .distinctBy { it.source to it.id }
            .sortedByDescending { it.publishedAt }
    }
}
