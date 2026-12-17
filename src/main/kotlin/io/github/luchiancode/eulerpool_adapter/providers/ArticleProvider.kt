package io.github.luchiancode.eulerpool_adapter.providers

import io.github.luchiancode.eulerpool_adapter.aggregator.SourceArticle

interface ArticleProvider {
    val name: String

    fun getLatestArticles(): List<SourceArticle>
}
