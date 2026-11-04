package com.example.myfunds.Models

/*
 * Represents an expense entered by the user.
 * Serializable allows the expense objects to be restored and saved when rememberSavable renders the scree.
* */
data class Expense(
    var name: String = "",
    var description: String = "",
    var amount: Double = 0.0,
    var category: String = "Food",
    var date: String = "",
)

// Validation Functions

// Checks that the expense name is not empty.
fun isValidName(name: String): Boolean {
    if (name.isEmpty()) {
        return false
    }

    return true
}

// Checks that the expense description is not empty.
fun isValidDescription(description: String): Boolean {
    if (description.isEmpty()) {
        return false
    }

    return true
}

// Checks that the expense amount is not negative.
fun isValidAmount(amount: Double): Boolean {
    if (amount < 0.00) {
        return false
    }

    return true
}

// Checks that the expense category is not empty.
fun isValidCategory(category: String): Boolean {
    if (category.isEmpty()) {
        return false
    }

    return true
}

// Checks that the expense date is not empty.
fun isValidDate(date: String): Boolean {
    if (date.isEmpty()) {
        return false
    }

    return true
}
