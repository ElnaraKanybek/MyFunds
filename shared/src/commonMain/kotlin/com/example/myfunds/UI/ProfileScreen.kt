package com.example.myfunds.UI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.SubcomposeAsyncImage
import com.example.myfunds.ViewModels.ProfileViewModel
import com.example.myfunds.theme.MyFundsColors

@Composable
fun ProfileScreen(
    onSignOut: () -> Unit,
    viewModel: ProfileViewModel = viewModel { ProfileViewModel() },
) {
    LaunchedEffect(Unit) { viewModel.load() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyFundsColors.White)
            .verticalScroll(rememberScrollState()),
    ) {
        Header(viewModel)

        if (viewModel.loading) {
            Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MyFundsColors.Teal)
            }
            return@Column
        }

        Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            viewModel.message?.let {
                Text(it, color = MyFundsColors.Success, fontWeight = FontWeight.Bold)
            }
            if (viewModel.errors.isNotEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MyFundsColors.ErrorBackground),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(Modifier.padding(14.dp)) {
                        viewModel.errors.forEach { Text(it, color = MyFundsColors.TextPrimary) }
                    }
                }
            }

            if (viewModel.editing) EditCard(viewModel) else ViewCard(viewModel)

            if (!viewModel.editing) {
                OutlinedButton(
                    onClick = onSignOut,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, MyFundsColors.Error),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MyFundsColors.Error),
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
                    Spacer(Modifier.width(10.dp))
                    Text("Sign out", fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }

    if (viewModel.avatarDialogOpen) AvatarDialog(viewModel)
}

// ---------------------------------------------------------------- Header

@Composable
private fun Header(viewModel: ProfileViewModel) {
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
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(MyFundsColors.Lavender)
                        .clickable(onClick = viewModel::openAvatarDialog),
                    contentAlignment = Alignment.Center,
                ) {
                    val url = profile.avatarUrl
                    val initials = initialsOf(profile.name)
                    if (url != null) {
                        // Downloads the picture from the link; shows the initials if it can't be loaded.
                        SubcomposeAsyncImage(
                            model = url,
                            contentDescription = "Profile photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                            loading = {
                                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    CircularProgressIndicator(color = MyFundsColors.Teal, modifier = Modifier.size(28.dp))
                                }
                            },
                            error = {
                                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    AvatarFallback(initials)
                                }
                            },
                        )
                    } else {
                        AvatarFallback(initials)
                    }
                }
                // Small camera badge: tap to set the photo link
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(MyFundsColors.Teal)
                        .clickable(onClick = viewModel::openAvatarDialog),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = "Change photo", tint = MyFundsColors.TextPrimary, modifier = Modifier.size(18.dp))
                }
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

@Composable
private fun AvatarFallback(initials: String) {
    if (initials.isEmpty()) {
        Icon(Icons.Default.Person, contentDescription = null, tint = MyFundsColors.TextPrimary, modifier = Modifier.size(44.dp))
    } else {
        Text(initials, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = MyFundsColors.TextPrimary)
    }
}

/** "Alex Morgan" -> "AM", "Alex" -> "A", blank -> "". */
private fun initialsOf(name: String): String =
    name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.take(2)
        .joinToString("") { it.first().uppercase() }

@Composable
private fun BoxScope.Blob(color: Color, size: Dp, alignment: Alignment, x: Dp, y: Dp) {
    Box(
        modifier = Modifier
            .align(alignment)
            .offset(x = x, y = y)
            .size(size)
            .clip(CircleShape)
            .background(color),
    )
}

// ------------------------------------------------------------ Photo dialog

@Composable
private fun AvatarDialog(viewModel: ProfileViewModel) {
    AlertDialog(
        onDismissRequest = viewModel::closeAvatarDialog,
        title = { Text("Profile photo", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "Paste the link of an image. It must start with https://",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary,
                )
                OutlinedTextField(
                    value = viewModel.avatarUrlField,
                    onValueChange = viewModel::onAvatarUrlChange,
                    label = { Text("Image link") },
                    singleLine = true,
                    isError = viewModel.avatarError != null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                    modifier = Modifier.fillMaxWidth(),
                )
                viewModel.avatarError?.let {
                    Text(it, color = MyFundsColors.Error, style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = viewModel::saveAvatarUrl, enabled = !viewModel.avatarBusy) {
                Text(if (viewModel.avatarBusy) "Saving..." else "Save", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            Row {
                if (viewModel.profile.avatarUrl != null) {
                    TextButton(onClick = viewModel::removePhoto, enabled = !viewModel.avatarBusy) {
                        Text("Remove", color = MyFundsColors.Error)
                    }
                }
                TextButton(onClick = viewModel::closeAvatarDialog) { Text("Cancel") }
            }
        },
    )
}

// ------------------------------------------------------------- View mode

@Composable
private fun ViewCard(viewModel: ProfileViewModel) {
    val p = viewModel.profile
    SectionCard("Personal information") {
        InfoRow(Icons.Default.Person, "Name", p.name.ifBlank { "Not added" }, p.name.isNotBlank())
        HorizontalDivider(color = MyFundsColors.Divider)
        InfoRow(Icons.Default.Email, "Email", p.email.ifBlank { "Not added" }, p.email.isNotBlank())
        HorizontalDivider(color = MyFundsColors.Divider)
        InfoRow(Icons.Default.Phone, "Phone", p.phone.ifBlank { "Not added" }, p.phone.isNotBlank())
    }
}

@Composable
private fun InfoRow(icon: ImageVector, label: String, value: String, filled: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        IconBox(icon)
        Spacer(Modifier.width(14.dp))
        Column {
            Text(label, style = MaterialTheme.typography.bodySmall, color = MyFundsColors.TextSecondary)
            Text(
                value,
                fontWeight = if (filled) FontWeight.Bold else FontWeight.Normal,
                color = if (filled) MyFundsColors.TextPrimary else MyFundsColors.TextDisabled,
            )
        }
    }
}

// ------------------------------------------------------------- Edit mode

@Composable
private fun EditCard(viewModel: ProfileViewModel) {
    SectionCard("Personal information") {
        ProfileField(viewModel.nameField, viewModel::onNameChange, "Name", Icons.Default.Person)
        Spacer(Modifier.height(12.dp))
        ProfileField(viewModel.profile.email, {}, "Email", Icons.Default.Email, KeyboardType.Email, enabled = false)
        Spacer(Modifier.height(12.dp))
        ProfileField(viewModel.phoneField, viewModel::onPhoneChange, "Phone (optional)", Icons.Default.Phone, KeyboardType.Phone)
    }
    Button(
        onClick = viewModel::save,
        enabled = !viewModel.saving,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
        modifier = Modifier.fillMaxWidth().height(56.dp),
    ) { Text(if (viewModel.saving) "Saving..." else "Save changes", fontWeight = FontWeight.Bold) }
    TextButton(onClick = viewModel::cancelEdit, modifier = Modifier.fillMaxWidth()) {
        Text("Cancel", fontWeight = FontWeight.Bold, color = MyFundsColors.TextSecondary)
    }
}

@Composable
private fun ProfileField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    enabled: Boolean = true,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        enabled = enabled,
        shape = RoundedCornerShape(24.dp),
        leadingIcon = { IconBox(icon, size = 40.dp) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = MyFundsColors.Border,
            focusedBorderColor = MyFundsColors.Teal,
            disabledBorderColor = MyFundsColors.Border,
            disabledTextColor = MyFundsColors.TextSecondary,
            disabledLabelColor = MyFundsColors.TextSecondary,
        ),
        modifier = Modifier.fillMaxWidth(),
    )
}

// --------------------------------------------------------------- Pieces

@Composable
private fun SectionCard(title: String, content: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MyFundsColors.White),
        border = BorderStroke(1.dp, MyFundsColors.Border),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun IconBox(icon: ImageVector, size: Dp = 44.dp) {
    Box(
        modifier = Modifier.size(size).clip(RoundedCornerShape(14.dp)).background(MyFundsColors.IconBackground),
        contentAlignment = Alignment.Center,
    ) { Icon(icon, contentDescription = null, tint = MyFundsColors.TextPrimary, modifier = Modifier.size(20.dp)) }
}