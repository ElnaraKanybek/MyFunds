
package com.example.myfunds.Supabase

import com.example.myfunds.Models.WishlistItem
import com.example.myfunds.Repositories.WishListRepository
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Handles wishlist data operations through Supabase.
 *
 * This repository implements WishListRepository and connects the
 * application to the Supabase wishlist_items table.
 *
 * It retrieves wishlist items belonging to the currently authenticated
 * user and saves updated wishlist data by replacing the user's existing
 * records with the supplied list.
 *
 * @property db Provides access to the configured Supabase client.
 *
 * AI Contribution: 100%.
 * AI assistance was used to generate and structure the Supabase
 * database integration and serialization logic.
 *
 * By:Youana
 */
@Serializable
private data class WishlistRow(
    @SerialName("user_id")
    val userId: String,
    val name: String,
    val price: Double
)

class SupabaseWishlistRepository : WishListRepository {

    private val db get() = SupabaseProvider.client

    override suspend fun getWishListItems(): List<WishlistItem> {
        val userId = AuthRepository.currentUserId()
            ?: throw IllegalStateException("You must be signed in.")

        return db.from("wishlist_items")
            .select {
                filter {
                    eq("user_id", userId)
                }
            }
            .decodeList<WishlistRow>()
            .map {
                WishlistItem(
                    name = it.name,
                    price = it.price
                )
            }
    }

    override suspend fun saveWishList(items: List<WishlistItem>) {
        val userId = AuthRepository.currentUserId()
            ?: throw IllegalStateException("You must be signed in.")

        // Replace the user's existing wishlist.
        db.from("wishlist_items").delete {
            filter {
                eq("user_id", userId)
            }
        }

        if (items.isNotEmpty()) {
            db.from("wishlist_items").insert(
                items.map { item ->
                    WishlistRow(
                        userId = userId,
                        name = item.name,
                        price = item.price
                    )
                }
            )
        }
    }
}
