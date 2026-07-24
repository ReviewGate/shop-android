package com.shelf.shop.common

import java.util.Locale

/**
 * Money is whole cents (Long) at every level (DTO, model, screen state).
 * Float/Double are banned for money: 0.1 + 0.2 != 0.3, and on order totals that diverges from the till.
 */
object Money {

    const val CENTS_IN_DOLLAR = 100L

    /** Cents → "$1,234.56". The single place where money is formatted for the UI. */
    fun formatCents(cents: Long): String {
        val dollars = cents / CENTS_IN_DOLLAR
        val remainder = cents % CENTS_IN_DOLLAR

        return String.format(Locale.US, "$%,d.%02d", dollars, remainder)
    }
}
