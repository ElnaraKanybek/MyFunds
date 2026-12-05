package com.example.myfunds.UI.profile

/** "Alex Morgan" -> "AM", "Alex" -> "A", blank -> "". */
internal fun initialsOf(name: String): String =
    name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.take(2)
        .joinToString("") { it.first().uppercase() }