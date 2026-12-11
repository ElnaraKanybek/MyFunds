package com.example.myfunds.Repositories

import com.example.myfunds.Models.WishlistItem
import com.example.myfunds.Supabase.SupabaseWishlistRepository

/**
 * Defines the operations for retrieving and saving a user's wishlist.
 *
 * The repository provides an abstraction between the application
 * and the Supabase implementation, allowing wishlist data to be
 * accessed and updated without depending directly on database logic.
 *
 * @property repository The active implementation of WishListRepository.
 *
 * AI Contribution: 0%.
 * This interface and provider were implemented without AI assistance.
 *
 * By:Youana
 */
interface WishListRepository{
    suspend fun  getWishListItems() : List<WishlistItem>

    suspend fun saveWishList(items: List<WishlistItem>)
}

object WishListRepositoryProvider{
    val repository: WishListRepository = SupabaseWishlistRepository()
}