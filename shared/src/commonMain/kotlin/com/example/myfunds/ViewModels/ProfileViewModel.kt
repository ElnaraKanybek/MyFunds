package com.example.myfunds.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.ImageBitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Supabase.ProfileRepository
import com.example.myfunds.Supabase.UserProfile
import com.example.myfunds.Utils.ProfileValidator
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.compressImage
import io.github.vinceglb.filekit.readBytes
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.decodeToImageBitmap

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

    /** The decoded profile photo, or null to show the initials. */
    var avatar by mutableStateOf<ImageBitmap?>(null)
        private set
    var avatarBusy by mutableStateOf(false)
        private set

    var nameField by mutableStateOf("")
        private set
    var phoneField by mutableStateOf("")
        private set

    var errors by mutableStateOf(listOf<String>())
        private set
    var message by mutableStateOf<String?>(null)
        private set

    /** Loads name, email, phone and photo of the signed-in account. */
    fun load() {
        loading = true
        editing = false
        errors = emptyList()
        message = null
        profile = UserProfile("", "", "")
        avatar = null
        viewModelScope.launch {
            try {
                profile = ProfileRepository.load()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not load your profile: ${e.message ?: "unknown error"}")
            }
            loading = false

            // The photo is loaded after the profile, so a slow or failed download never blocks the screen.
            profile.avatarPath?.let { path ->
                try {
                    avatar = ProfileRepository.loadAvatar(path).decodeToImageBitmap()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    avatar = null
                }
            }
        }
    }

    // ------------------------------------------------------------ Photo

    /** Resizes the picked image to a small JPEG, uploads it and shows it. */
    fun onPhotoPicked(file: PlatformFile) {
        if (avatarBusy) return
        avatarBusy = true
        errors = emptyList()
        message = null
        viewModelScope.launch {
            try {
                val original = file.readBytes()
                val jpeg = FileKit.compressImage(
                    bytes = original,
                    quality = 80,
                    maxWidth = 512,
                    maxHeight = 512,
                )
                if (jpeg.size > MAX_AVATAR_BYTES) {
                    errors = listOf("That photo is too large. Please choose a smaller one.")
                    return@launch
                }

                val path = ProfileRepository.saveAvatar(jpeg)
                avatar = jpeg.decodeToImageBitmap()
                profile = profile.copy(avatarPath = path)
                message = "Photo updated!"
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not update your photo: ${e.message ?: "unknown error"}")
            } finally {
                avatarBusy = false
            }
        }
    }

    fun removePhoto() {
        val path = profile.avatarPath ?: return
        if (avatarBusy) return
        avatarBusy = true
        errors = emptyList()
        message = null
        viewModelScope.launch {
            try {
                ProfileRepository.removeAvatar(path)
                avatar = null
                profile = profile.copy(avatarPath = null)
                message = "Photo removed."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not remove your photo: ${e.message ?: "unknown error"}")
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
                profile = saved.copy(avatarPath = profile.avatarPath)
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

    private companion object {
        const val MAX_AVATAR_BYTES = 2_000_000 // the bucket accepts up to 2 MB
    }
}