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

data class WishlistItem(
    val name: String,
    val price: Double
)

@Composable
fun WishlistCard(
    items: List<WishlistItem>,
    onAddToWishlist: () -> Unit,
    onBought: (WishlistItem) -> Unit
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

            if (items.isEmpty()) {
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
                                style = MaterialTheme.typography.bodyMedium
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
