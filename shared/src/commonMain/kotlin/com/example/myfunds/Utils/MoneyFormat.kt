package com.example.myfunds.Utils

import kotlin.math.abs
import kotlin.math.round

fun formatMoney(value: Double): String {
    val cents = round(value * 100).toLong()
    val sign = if (cents < 0) "-" else ""
    val absCents = abs(cents)
    return "$sign\$${absCents / 100}.${(absCents % 100).toString().padStart(2, '0')}"
}