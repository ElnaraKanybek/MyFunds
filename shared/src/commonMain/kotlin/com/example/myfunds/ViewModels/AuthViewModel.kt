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
import com.example.myfunds.Supabase.AuthRepository
import com.example.myfunds.Utils.AuthValidator
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    /** False until we know whether a saved session exists. */
    var ready by mutableStateOf(false)
        private set
    var signedIn by mutableStateOf(false)
        private set
    var loading by mutableStateOf(false)
        private set
    var errors by mutableStateOf(listOf<String>())
        private set
    var notice by mutableStateOf<String?>(null)
        private set

    init {
        viewModelScope.launch {
            try {
                AuthRepository.awaitReady()
                signedIn = AuthRepository.isSignedIn()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                signedIn = false
            }
            ready = true
        }
    }

    fun clearMessages() {
        errors = emptyList()
        notice = null
    }

    fun login(email: String, password: String) {
        if (loading) return
        val problems = AuthValidator.validateLogin(email, password)
        if (problems.isNotEmpty()) { errors = problems; notice = null; return }

        launchAuth {
            try {
                AuthRepository.login(email.trim(), password)
                signedIn = true
            } catch (e: RestException) {
                // One general message: never reveal whether the email or the password was wrong.
                errors = listOf("Incorrect email or password.")
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        if (loading) return
        val problems = AuthValidator.validateRegistration(name, email, password)
        if (problems.isNotEmpty()) { errors = problems; notice = null; return }

        launchAuth {
            try {
                AuthRepository.register(name.trim(), email.trim(), password)
                if (AuthRepository.isSignedIn()) {
                    signedIn = true
                } else {
                    notice = "Account created. Check your email to confirm it, then sign in."
                }
            } catch (e: RestException) {
                errors = listOf("Could not create the account. This email may already be in use.")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try {
                AuthRepository.logout()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Even if the server call fails, leave the signed-in screens.
            }
            signedIn = false
            clearMessages()
        }
    }

    private fun launchAuth(block: suspend () -> Unit) {
        clearMessages()
        loading = true
        viewModelScope.launch {
            try {
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not connect. Check your internet connection and try again.")
            } finally {
                loading = false
            }
        }
    }
}