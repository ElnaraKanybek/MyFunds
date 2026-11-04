package com.example.myfunds.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Circular avatar shown in both the profile header and each saved-profile
 * card. Shows a generic person icon while [name] is empty, and switches to
 * the first letter of [name] once the user starts typing — this is what
 * demonstrates the screen updating live from user input via mutableState.
 *
 * @param name current name to derive the initial from (empty = show icon instead)
 * @param size diameter of the avatar circle, so it can be reused at a large
 *             size in the header and a smaller size on each card
 */

@Composable
fun Avatar(
    name: String,
    size: Dp,
) {
    Box(
        modifier =
            Modifier
                .size(size)
                .clip(RoundedCornerShape(50.dp))
                .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        if (name.isEmpty()) {
            Icon(
                Icons.Filled.Person,
                contentDescription = "Default avatar",
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(size / 2),
            )
        } else {
            Text(
                name.take(1).uppercase(),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}
