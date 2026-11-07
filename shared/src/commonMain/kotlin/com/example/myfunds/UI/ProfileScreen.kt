package com.example.myfunds.UI

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.Composables.Avatar
import com.example.myfunds.Composables.ProfileCard
import com.example.myfunds.Composables.ProfileForm
import com.example.myfunds.Models.Profile
import com.example.myfunds.Models.rememberMutableStateListOf

/**
 * The single screen of the app and the only stateful composable: it owns
 * every piece of state (the form fields, the showSaved flag, and the
 * profiles list) and passes values/callbacks down to the stateless
 * ProfileForm, Avatar, and ProfileCard composables.
 *
 * All form fields use rememberSaveable, and the list uses
 * rememberMutableStateListOf, so typed text and saved profiles both
 * survive device rotation instead of being wiped when the Activity is
 * recreated.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var about by rememberSaveable { mutableStateOf("") }
    var showSaved by rememberSaveable { mutableStateOf(false) }
    val profiles = rememberMutableStateListOf<Profile>()

    Scaffold(
        topBar = { TopAppBar(title = { Text("My Profile") }) },
    ) {
        LazyColumn(
            modifier = Modifier.padding(paddingValues = it).fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Avatar(name = name, size = 88.dp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(if (name.isEmpty()) "Your name" else name, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
            }
            item {
                ProfileForm(
                    name = name,
                    onNameChange = {
                        name = it
                        showSaved = false
                    },
                    email = email,
                    onEmailChange = { email = it },
                    phone = phone,
                    onPhoneChange = { phone = it },
                    about = about,
                    onAboutChange = { about = it },
                    showSaved = showSaved,
                    onSave = {
                        profiles.add(Profile(name, email, phone, about))
                        name = ""
                        email = ""
                        phone = ""
                        about = ""
                        showSaved = true
                    },
                )
            }
            item {
                Text("Saved Profiles (${profiles.size})", style = MaterialTheme.typography.titleMedium)
            }
            items(profiles) { profile ->
                // <-- this block
                ProfileCard(profile = profile, onDelete = { profiles.remove(profile) })
            }
        }
    }
}
