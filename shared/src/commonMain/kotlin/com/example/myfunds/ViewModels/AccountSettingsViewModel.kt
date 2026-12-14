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
import com.example.myfunds.Supabase.AccountRepository
import com.example.myfunds.Supabase.ProfileRepository
import com.example.myfunds.Supabase.WrongPasswordException
import com.example.myfunds.Utils.AccountValidator
import com.example.myfunds.Utils.AppCurrency
import com.example.myfunds.Utils.CurrencySettings
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

/** State of the Account Settings section: currency, change password and delete account. */
class AccountSettingsViewModel : ViewModel() {

    /** Success message shown at the top of the Profile screen. */
    var message by mutableStateOf<String?>(null)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    // ---------------------------------------------------------- Currency

    var currencyDialogOpen by mutableStateOf(false)
        private set
    var currencySaving by mutableStateOf(false)
        private set

    fun openCurrencyDialog() { clearMessages(); currencyDialogOpen = true }
    fun closeCurrencyDialog() { currencyDialogOpen = false }

    fun selectCurrency(currency: AppCurrency) {
        if (currencySaving) return
        val previous = CurrencySettings.current
        if (currency == previous) { currencyDialogOpen = false; return }

        currencySaving = true
        CurrencySettings.current = currency // update every screen right away
        viewModelScope.launch {
            try {
                ProfileRepository.saveCurrency(currency.code)
                message = "Currency set to ${currency.code}."
                currencyDialogOpen = false
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                CurrencySettings.current = previous
                error = "Could not save the currency: ${e.message ?: "unknown error"}"
                currencyDialogOpen = false
            } finally {
                currencySaving = false
            }
        }
    }

    // ----------------------------------------------------- Change password

    var passwordDialogOpen by mutableStateOf(false)
        private set
    var currentPassword by mutableStateOf("")
        private set
    var newPassword by mutableStateOf("")
        private set
    var confirmPassword by mutableStateOf("")
        private set
    var passwordErrors by mutableStateOf(listOf<String>())
        private set
    var passwordSaving by mutableStateOf(false)
        private set

    fun openPasswordDialog() {
        clearMessages()
        currentPassword = ""
        newPassword = ""
        confirmPassword = ""
        passwordErrors = emptyList()
        passwordDialogOpen = true
    }

    fun closePasswordDialog() {
        if (passwordSaving) return
        passwordDialogOpen = false
        currentPassword = ""
        newPassword = ""
        confirmPassword = ""
    }

    fun onCurrentPasswordChange(value: String) { currentPassword = value }
    fun onNewPasswordChange(value: String) { newPassword = value }
    fun onConfirmPasswordChange(value: String) { confirmPassword = value }

    fun changePassword() {
        if (passwordSaving) return
        val problems = AccountValidator.validatePasswordChange(currentPassword, newPassword, confirmPassword)
        if (problems.isNotEmpty()) { passwordErrors = problems; return }

        passwordErrors = emptyList()
        passwordSaving = true
        viewModelScope.launch {
            try {
                AccountRepository.changePassword(currentPassword, newPassword)
                passwordSaving = false
                closePasswordDialog()
                message = "Password changed."
            } catch (e: CancellationException) {
                throw e
            } catch (e: WrongPasswordException) {
                passwordErrors = listOf("Current password is incorrect.")
            } catch (e: Exception) {
                passwordErrors = listOf("Could not change the password: ${e.message ?: "unknown error"}")
            } finally {
                passwordSaving = false
            }
        }
    }

    // ------------------------------------------------------ Delete account

    var deleteDialogOpen by mutableStateOf(false)
        private set
    var deleteConfirmText by mutableStateOf("")
        private set
    var deleteError by mutableStateOf<String?>(null)
        private set
    var deleting by mutableStateOf(false)
        private set

    val canDelete: Boolean get() = AccountValidator.isDeleteConfirmed(deleteConfirmText) && !deleting

    fun openDeleteDialog() {
        clearMessages()
        deleteConfirmText = ""
        deleteError = null
        deleteDialogOpen = true
    }

    fun closeDeleteDialog() {
        if (deleting) return
        deleteDialogOpen = false
    }

    fun onDeleteConfirmChange(value: String) {
        deleteConfirmText = value
        deleteError = null
    }

    /** Deletes everything, then [onDeleted] leaves the signed-in screens. */
    fun deleteAccount(onDeleted: () -> Unit) {
        if (!canDelete) return
        deleting = true
        deleteError = null
        viewModelScope.launch {
            try {
                AccountRepository.deleteAccount()
                CurrencySettings.reset()
                deleteDialogOpen = false
                onDeleted()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                deleteError = "Could not delete the account: ${e.message ?: "unknown error"}"
            } finally {
                deleting = false
            }
        }
    }

    /** Called when the Profile screen opens, so nothing carries over from a previous account. */
    fun reset() {
        clearMessages()
        currencyDialogOpen = false
        passwordDialogOpen = false
        deleteDialogOpen = false
        currentPassword = ""
        newPassword = ""
        confirmPassword = ""
        passwordErrors = emptyList()
        deleteConfirmText = ""
        deleteError = null
    }

    private fun clearMessages() {
        message = null
        error = null
    }
}