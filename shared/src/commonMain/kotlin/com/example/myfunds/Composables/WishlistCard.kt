
package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.theme.MyFundsColors
import com.example.myfunds.Models.WishlistItem


/**
 * Displays the user's wishlist and provides actions to manage
 * saved purchase items.
 *
 * The card includes:
 * - A header displaying the wishlist title and item count.
 * - A loading indicator while wishlist information is retrieved.
 * - An error message when wishlist operations fail.
 * - An empty-state message when no items have been added.
 * - A list of saved items displaying their names and prices.
 * - An "I Bought It!" action for each wishlist item.
 * - An "Add to Wishlist" button.
 *
 * The component receives wishlist information and callback
 * functions from the ViewModel. It does not directly access
 * the database.
 *
 * @param items The list of wishlist items to display.
 * @param onAddToWishlist Callback invoked when the user requests
 *                        to add an item to the wishlist.
 * @param onBought Callback invoked when the user marks an item
 *                 as purchased.
 * @param isLoading Indicates whether wishlist information is
 *                  currently being loaded.
 * @param errorMessage Optional error message displayed when
 *                     a wishlist operation fails.
 *
 * AI Contribution: 100%.
 * AI assisted with developing and organizing the wishlist UI
 * into a reusable Composable component.
 * I gave AI the mockup for the WishList section of the CanIAffordIt Screen.
 *
 * AI assistance was used to structure the wishlist layout,
 * loading and empty states, error handling display, item list,
 * and action buttons.
 *
 * The wishlist data management and Supabase database operations
 * are handled separately by the repository and ViewModel.
 *
 * By:Youana
 */
@Composable
fun WishlistCard(
    items: List<WishlistItem>,
    onAddToWishlist: () -> Unit,
    onBought: (WishlistItem) -> Unit,
    isLoading: Boolean = false,
    errorMessage: String? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MyFundsColors.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Wishlist",
                    tint = MyFundsColors.TealDark
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "My Wishlist (${items.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = MyFundsColors.TextPrimary
                )
            }

            // Loading indicator
            if (isLoading) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(28.dp),
                        strokeWidth = 3.dp
                    )
                }
            }

            // Error message
            errorMessage?.let { error ->
                Text(
                    text = error,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }

            // Wishlist items
            if (!isLoading && items.isEmpty() && errorMessage == null) {
                Text(
                    text = "Your wishlist is empty. Add an item you are saving for!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary
                )
            } else {
                items.forEach { item ->

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingBag,
                            contentDescription = null,
                            tint = MyFundsColors.TealDark
                        )

                        Spacer(Modifier.width(10.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = item.name,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MyFundsColors.TextPrimary
                            )

                            Text(
                                text = formatMoney(item.price),
                                style = MaterialTheme.typography.bodySmall,
                                color = MyFundsColors.TextSecondary
                            )
                        }

                        TextButton(
                            onClick = { onBought(item) }
                        ) {
                            Text("I Bought It!")
                        }
                    }

                    HorizontalDivider()
                }
            }

            // Add to wishlist
            OutlinedButton(
                onClick = onAddToWishlist,
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text("Add to Wishlist")
            }
        }
    }
}
