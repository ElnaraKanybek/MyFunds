package com.example.myfunds.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Supabase.EmailChange
import com.example.myfunds.Supabase.ProfileRepository
import com.example.myfunds.Supabase.UserProfile
import com.example.myfunds.Utils.ProfileValidator
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    var loading by mutableStateOf(true)
        private set
    var saving by mutableStateOf(false)
        private set
    var editing by mutableStateOf(false)
        private set

    /** The saved values shown in view mode. */
    var profile by mutableStateOf(UserProfile("", "", ""))
        private set

    var nameField by mutableStateOf("")
        private set
    var emailField by mutableStateOf("")
        private set
    var phoneField by mutableStateOf("")
        private set

    var errors by mutableStateOf(listOf<String>())
        private set
    var message by mutableStateOf<String?>(null)
        private set

    /** Loads name, email and phone of the signed-in account. */
    fun load() {
        loading = true
        editing = false
        errors = emptyList()
        message = null
        profile = UserProfile("", "", "")
        viewModelScope.launch {
            try {
                profile = ProfileRepository.load()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not load your profile: ${e.message ?: "unknown error"}")
            }
            loading = false
        }
    }

    fun startEdit() {
        nameField = profile.name
        emailField = profile.email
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
    fun onEmailChange(value: String) { emailField = value }
    fun onPhoneChange(value: String) { phoneField = value }

    fun save() {
        if (saving) return
        val problems = ProfileValidator.validate(nameField, emailField, phoneField)
        if (problems.isNotEmpty()) { errors = problems; return }

        errors = emptyList()
        saving = true
        viewModelScope.launch {
            try {
                val result = ProfileRepository.save(nameField, emailField, phoneField)
                profile = result.profile
                editing = false
                message = when (result.emailChange) {
                    EmailChange.PENDING_CONFIRMATION ->
                        "Profile saved. Check your new email to confirm the change."
                    else -> "Profile saved!"
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: RestException) {
                errors = listOf("Could not save your changes. That email may already be in use.")
            } catch (e: Exception) {
                errors = listOf("Could not save your changes: ${e.message ?: "unknown error"}")
            } finally {
                saving = false
            }
        }
    }
}