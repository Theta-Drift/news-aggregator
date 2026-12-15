package io.github.luchiancode.eulerpool_adapter.domain

import java.math.BigDecimal
import java.time.Instant

data class EPQuote(
    val ticker: String,
    val price: BigDecimal?,
    val fetchedAt: Instant,
)
