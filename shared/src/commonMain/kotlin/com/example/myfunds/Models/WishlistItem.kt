package com.example.myfunds.Models


/**
 * Represents an individual item saved in the user's wishlist.
 *
 * Each wishlist item contains its name and purchase price.
 * This data class is used to store and transfer wishlist
 * information between the application, ViewModel, and repository.
 *
 * @param name The name of the item saved in the wishlist.
 * @param price The item's purchase price.
 *
 * AI Contribution: 0%.
 * This data class was originally implemented without AI assistance.
 *
 * By:Youana
 */
data class WishlistItem(
    val name: String,
    val price: Double
)
