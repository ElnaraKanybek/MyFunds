package com.example.myfunds.Models

/** One spending category: how much is planned and how much was recorded so far. */
data class CategoryBudget(
    val category: String,
    val budgeted: Double,
    val spent: Double,
)

/** The six fixed categories from our proposal. */
val budgetCategories = listOf("Food", "School", "Transportation", "Entertainment", "Shopping", "Bills")