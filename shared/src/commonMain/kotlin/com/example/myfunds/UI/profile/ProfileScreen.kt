/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.ViewModels.AccountSettingsViewModel
import com.example.myfunds.ViewModels.ProfileViewModel
import com.example.myfunds.theme.MyFundsColors

/** Screen only wires state together; every visual piece lives in its own file in this folder. */
@Composable
fun ProfileScreen(
    onSignOut: () -> Unit,
    viewModel: ProfileViewModel = viewModel { ProfileViewModel() },
    settings: AccountSettingsViewModel = viewModel { AccountSettingsViewModel() },
) {
    LaunchedEffect(Unit) {
        settings.reset()
        viewModel.load()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyFundsColors.White)
            .verticalScroll(rememberScrollState()),
    ) {
        ProfileHeader(viewModel)

        if (viewModel.loading) {
            Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MyFundsColors.Teal)
            }
            return@Column
        }

        Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            listOfNotNull(viewModel.message, settings.message).forEach {
                Text(it, color = MyFundsColors.Success, fontWeight = FontWeight.Bold)
            }
            settings.error?.let {
                Text(it, color = MyFundsColors.Error, fontWeight = FontWeight.Bold)
            }
            if (viewModel.errors.isNotEmpty()) ProfileErrorCard(viewModel.errors)

            if (viewModel.editing) ProfileEditCard(viewModel) else ProfileViewCard(viewModel)

            if (!viewModel.editing) {
                BadgesCard(viewModel.earnedBadges, viewModel.badgesError)
                AccountSettingsCard(settings)
                SignOutButton(onSignOut)
            }
            Spacer(Modifier.height(8.dp))
        }
    }

    if (viewModel.avatarDialogOpen) AvatarDialog(viewModel)
    if (settings.currencyDialogOpen) CurrencyDialog(settings)
    if (settings.passwordDialogOpen) ChangePasswordDialog(settings)
    if (settings.deleteDialogOpen) DeleteAccountDialog(settings, onDeleted = onSignOut)
}