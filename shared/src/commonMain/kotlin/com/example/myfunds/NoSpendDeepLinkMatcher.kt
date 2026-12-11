/*
 * Owner: Elnara Kanybek
 * Deep link from the Impulse Pause launcher into the No-Spend Challenge.
 * AI assisted
 */

package com.example.myfunds

import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.deeplink.DeepLinkUri
import androidx.navigation3.runtime.deeplink.UriDeepLinkMatcher
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer

/**
 * What the launcher sends: how many days to resist, and the item the user
 * was about to buy (shown on the No-Spend screen as the reason).
 */
@Serializable
data class NoSpendScreenKey(val days: Int, val item: String) : NavKey

// Maps: example://compose.deeplink/nospend?days=14&item=Sneakers
//   -> NoSpendScreenKey(days = 14, item = "Sneakers")
val noSpendMatcher = UriDeepLinkMatcher(
    uriPattern = DeepLinkUri("example://compose.deeplink/nospend?days={days}&item={item}"),
    serializer = serializer<NoSpendScreenKey>()
)

/** Turns "New%20sneakers" or "New+sneakers" back into "New sneakers". */
fun decodeUriText(text: String): String {
    val plain = text.replace('+', ' ')
    val bytes = ArrayList<Byte>()
    var i = 0
    while (i < plain.length) {
        val hex = if (plain[i] == '%' && i + 3 <= plain.length) {
            plain.substring(i + 1, i + 3).toIntOrNull(16)
        } else {
            null
        }
        if (hex != null) {
            bytes.add(hex.toByte())
            i += 3
        } else {
            plain[i].toString().encodeToByteArray().forEach { bytes.add(it) }
            i++
        }
    }
    return bytes.toByteArray().decodeToString()
}
