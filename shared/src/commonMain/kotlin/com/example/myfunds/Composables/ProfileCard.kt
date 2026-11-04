package com.example.myfunds.Composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.Profile

/**
 * Displays one saved [Profile] as a Material Card inside the Saved Profiles
 * list. Stateless: it doesn't touch the profiles list itself, it just shows
 * the data it's given and reports a delete request upward through
 * [onDelete] (state hoisting), so ProfileScreen stays the single source
 * of truth for the list.
 *
 * @param profile the saved profile to display
 * @param onDelete called when the user taps Delete on this card
 */

@Composable
fun ProfileCard(
    profile: Profile,
    onDelete: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(modifier = Modifier.padding(12.dp)) {
            Avatar(name = profile.name, size = 48.dp)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(profile.name, style = MaterialTheme.typography.titleMedium)
                Text(profile.email, style = MaterialTheme.typography.bodyMedium)
                if (profile.phone.isNotEmpty()) {
                    Text(profile.phone, style = MaterialTheme.typography.bodyMedium)
                }
                if (profile.about.isNotEmpty()) {
                    Text(profile.about, style = MaterialTheme.typography.bodySmall)
                }
                TextButton(onClick = onDelete) { Text("Delete") }
            }
        }
    }
}
