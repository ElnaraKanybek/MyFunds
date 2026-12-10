/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Supabase.BadgeRepository
import com.example.myfunds.Supabase.ProfileRepository
import com.example.myfunds.Supabase.UserProfile
import com.example.myfunds.Utils.AppCurrency
import com.example.myfunds.Utils.CurrencySettings
import com.example.myfunds.Utils.ProfileValidator
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    var loading by mutableStateOf(true)
        private set
    var saving by mutableStateOf(false)
        private set
    var editing by mutableStateOf(false)
        private set

    /** The saved values shown in view mode. The email is read-only. */
    var profile by mutableStateOf(UserProfile("", "", ""))
        private set

    var nameField by mutableStateOf("")
        private set
    var phoneField by mutableStateOf("")
        private set

    // Profile photo (loaded from a link)
    var avatarDialogOpen by mutableStateOf(false)
        private set
    var avatarUrlField by mutableStateOf("")
        private set
    var avatarError by mutableStateOf<String?>(null)
        private set
    var avatarBusy by mutableStateOf(false)
        private set

    // Badges earned in the No-Spend Challenge (ids from Models.Badge)
    var earnedBadges by mutableStateOf(setOf<String>())
        private set
    var badgesError by mutableStateOf<String?>(null)
        private set

    var errors by mutableStateOf(listOf<String>())
        private set
    var message by mutableStateOf<String?>(null)
        private set

    /** Loads name, email, phone, photo link, currency and badges of the signed-in account. */
    fun load() {
        loading = true
        editing = false
        avatarDialogOpen = false
        errors = emptyList()
        message = null
        profile = UserProfile("", "", "")
        viewModelScope.launch {
            try {
                profile = ProfileRepository.load()
                CurrencySettings.current = AppCurrency.fromCode(profile.currency)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not load your profile: ${e.message ?: "unknown error"}")
            }
            loading = false
            loadBadges()
        }
    }

    /** Badges load separately: if they fail, the rest of the profile still shows. */
    private fun loadBadges() {
        badgesError = null
        viewModelScope.launch {
            try {
                earnedBadges = BadgeRepository.loadEarned()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                earnedBadges = emptySet()
                badgesError = "Could not load your badges."
            }
        }
    }

    // ------------------------------------------------------------ Photo

    fun openAvatarDialog() {
        avatarUrlField = profile.avatarUrl.orEmpty()
        avatarError = null
        avatarDialogOpen = true
    }

    fun closeAvatarDialog() {
        avatarDialogOpen = false
        avatarError = null
    }

    fun onAvatarUrlChange(value: String) {
        avatarUrlField = value
        avatarError = null
    }

    fun saveAvatarUrl() {
        val url = avatarUrlField.trim()
        if (url.isEmpty()) {
            avatarError = "Paste an image link, or tap Remove."
            return
        }
        if (!ProfileValidator.isValidImageUrl(url)) {
            avatarError = "Enter a valid link that starts with https://"
            return
        }
        setAvatar(url)
    }

    fun removePhoto() = setAvatar(null)

    private fun setAvatar(url: String?) {
        if (avatarBusy) return
        avatarBusy = true
        avatarError = null
        viewModelScope.launch {
            try {
                ProfileRepository.saveAvatarUrl(url)
                profile = profile.copy(avatarUrl = url)
                avatarDialogOpen = false
                message = if (url != null) "Photo updated!" else "Photo removed."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                avatarError = "Could not save the photo link: ${e.message ?: "unknown error"}"
            } finally {
                avatarBusy = false
            }
        }
    }

    // ------------------------------------------------------------- Edit

    fun startEdit() {
        nameField = profile.name
        phoneField = profile.phone
        errors = emptyList()
        message = null
        editing = true
    }

    fun cancelEdit() {
        editing = false
        errors = emptyList()
    }

    fun onNameChange(value: String) { nameField = value }
    fun onPhoneChange(value: String) { phoneField = value }

    fun save() {
        if (saving) return
        val problems = ProfileValidator.validate(nameField, phoneField)
        if (problems.isNotEmpty()) { errors = problems; return }

        errors = emptyList()
        saving = true
        viewModelScope.launch {
            try {
                val saved = ProfileRepository.save(nameField, phoneField)
                profile = saved.copy(avatarUrl = profile.avatarUrl, currency = profile.currency)
                editing = false
                message = "Profile saved!"
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not save your changes: ${e.message ?: "unknown error"}")
            } finally {
                saving = false
            }
        }
    }
}