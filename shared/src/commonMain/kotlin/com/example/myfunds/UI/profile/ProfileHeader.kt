/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myfunds.UI.components.Blob
import com.example.myfunds.ViewModels.ProfileViewModel
import com.example.myfunds.theme.MyFundsColors

/** Lavender header: avatar (with camera badge), name, email and the Edit button. */
@Composable
fun ProfileHeader(viewModel: ProfileViewModel) {
    val profile = viewModel.profile
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(MyFundsColors.LavenderLight),
    ) {
        Blob(MyFundsColors.PeriwinkleLight, 150.dp, Alignment.TopStart, (-40).dp, (-30).dp)
        Blob(MyFundsColors.Lavender, 140.dp, Alignment.TopEnd, 40.dp, (-30).dp)

        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 28.dp, horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                AvatarImage(profile.avatarUrl, profile.name, viewModel::openAvatarDialog)
                CameraBadge(viewModel::openAvatarDialog)
            }
            Spacer(Modifier.height(12.dp))
            Text(
                if (viewModel.editing) "Edit profile" else profile.name.ifBlank { "Your name" },
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MyFundsColors.TextPrimary,
                textAlign = TextAlign.Center,
            )
            Text(profile.email, color = MyFundsColors.TextSecondary)
            if (!viewModel.editing && !viewModel.loading) {
                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    onClick = viewModel::startEdit,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, MyFundsColors.Border),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MyFundsColors.TextPrimary),
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Edit profile", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}