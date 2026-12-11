/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.myfunds.UI.monthlysetup

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable

/** Calendar dialog. [onConfirm] receives the chosen date as an ISO string (yyyy-MM-dd). */
@Composable
fun PaydayDatePickerDialog(
    payday: String,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val state = rememberDatePickerState(initialSelectedDateMillis = paydayToMillis(payday))
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                state.selectedDateMillis?.let { onConfirm(millisToPayday(it)) }
                onDismiss()
            }) { Text("OK") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    ) { DatePicker(state = state) }
}