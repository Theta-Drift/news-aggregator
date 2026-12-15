package io.github.luchiancode.eulerpool_adapter.clients

import io.github.luchiancode.eulerpool_adapter.clients.dto.EquityInstrumentDto
import io.github.luchiancode.eulerpool_adapter.clients.dto.EulerpoolPageDto
import io.github.luchiancode.eulerpool_adapter.clients.dto.FinancialRatiosDto
import io.github.luchiancode.eulerpool_adapter.clients.dto.QuoteDto
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body

@Component
internal class FundamentalsClient(
    @param:Qualifier("eulerpoolClient") private val restClient: RestClient,
) {
    private companion object {
        const val QUOTES = "/market/quotes/latest?stocks={stocks}"
        const val RATIOS = "/datasets/ratios/{ticker}"
        const val EQUITIES = "/equity/list?offset={offset}&limit={limit}"
        const val ETFS = "/etf/list/{start}/{end}"
    }

    fun getQuotes(tickers: String): Map<String, QuoteDto>? =
        restClient.get().uri(QUOTES, tickers).retrieve().body<Map<String, QuoteDto>>()

    fun getRatios(ticker: String): FinancialRatiosDto? =
        restClient.get().uri(RATIOS, ticker).retrieve().body(FinancialRatiosDto::class.java)

    fun getEquities(offset: Long, limit: Int): EulerpoolPageDto<EquityInstrumentDto>? =
        restClient.get().uri(EQUITIES, offset, limit).retrieve().body<EulerpoolPageDto<EquityInstrumentDto>>()

    fun getEtfs(offset: Long, limit: Int): EulerpoolPageDto<String>? =
        restClient.get().uri(ETFS, offset, offset + limit).retrieve().body<EulerpoolPageDto<String>>()

}
