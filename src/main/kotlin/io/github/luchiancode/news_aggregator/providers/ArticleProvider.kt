package io.github.luchiancode.news_aggregator.providers

import io.github.luchiancode.news_aggregator.aggregator.SourceArticle

interface ArticleProvider {
    val name: String

    fun getLatestArticles(): List<SourceArticle>
}
