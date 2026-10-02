@file:OptIn(kotlin.time.ExperimentalTime::class)

package com.example.myfunds

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.math.round
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

// the character I'm using to glue the fields together / split them back apart for screen rotation
const val FIELD_SEPARATOR = "|"

// One budget's data, held as a normal object while we're working with it.
// This is NOT what actually lives in state — state stores the encoded
// String version (see encodeBudget/decodeBudget below). This is just
// easier to work with than a raw string every time we need a field.
data class BudgetEntry(
    val category: String,
    val amount: Double,
    val createdAt: Long, // when I first added it
    val updatedAt: Long, // last time I edited it
)

// squish a BudgetEntry into one string
// This is the form that actually gets stored in the saved list, since
// rememberSaveable can't save a List<BudgetEntry> without a custom Saver.
fun encodeBudget(entry: BudgetEntry): String =
    entry.category + FIELD_SEPARATOR + entry.amount + FIELD_SEPARATOR +
        entry.createdAt + FIELD_SEPARATOR + entry.updatedAt

// undo encodeBudget split the string back up and rebuild the BudgetEntry
// Assumes the string always has exactly 4 "|"-separated parts, in this
// order, since it was only ever produced by encodeBudget above.
fun decodeBudget(encoded: String): BudgetEntry {
    val parts = encoded.split(FIELD_SEPARATOR)
    val category = parts[0]
    val amount = parts[1].toDouble()
    val createdAt = parts[2].toLong()
    val updatedAt = parts[3].toLong()
    return BudgetEntry(category, amount, createdAt, updatedAt)
}

// One selectable budgeting strategy: a name for the toggle button, plus a
// short blurb shown underneath once it's picked.
data class BudgetingMethod(
    val displayName: String,
    val description: String,
)

val budgetingMethods =
    listOf(
        BudgetingMethod("50/30/20", "Roughly 50% of income to needs, 30% to wants, 20% to savings/debt."),
        BudgetingMethod("Envelope", "Give every category a fixed cash amount and stop spending once it's gone."),
        BudgetingMethod("Zero-Based", "Every dollar of income is assigned a job until income minus expenses equals zero."),
    )

// One quick-fill suggestion: tapping its button copies these values into
// the form fields, but doesn't save anything by itself.
data class BudgetPreset(
    val category: String,
    val amount: Double,
)

// Common starter categories/amounts shown as quick-fill buttons above the form.
val suggestedPresets =
    listOf(
        BudgetPreset("Rent", 1200.0),
        BudgetPreset("Groceries", 400.0),
        BudgetPreset("Transportation", 150.0),
        BudgetPreset("Savings", 300.0),
    )

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun BudgetScreen() {
    // the actual list of budgets, stored as encoded strings. starts empty.
    var budgets by rememberSaveable { mutableStateOf(listOf<String>()) }

    // whatever's currently typed in the two boxes
    var categoryInput by rememberSaveable { mutableStateOf("") }
    var amountInput by rememberSaveable { mutableStateOf("") }

    // which budget (by index) I'm currently editing. -1 means "not
    // editing anything" - there's no real index -1 so it's safe to use
    // as an "off" value
    var editingIndex by rememberSaveable { mutableStateOf(-1) }

    // which budgeting method button is highlighted right now
    var selectedMethodIndex by rememberSaveable { mutableStateOf(0) }

    // error messages under each field, null = no error. these don't need
    // to survive rotation (no big deal if an in-progress error resets) so
    // plain remember is fine here instead of rememberSaveable
    var categoryError by remember { mutableStateOf<String?>(null) }
    var amountError by remember { mutableStateOf<String?>(null) }

    // just a shortcut so I don't have to write "editingIndex != -1"
    // everywhere
    val isEditing = editingIndex != -1

    // (currencyFormat removed: formatCurrency() at the bottom of this file
    // does the same job in plain Kotlin)

    var runningTotal = 0.0
    for (b in budgets) {
        val entry = decodeBudget(b)
        runningTotal = runningTotal + entry.amount
    }

    // Scaffold gives me the top bar for free, and hands me "padding" so my
    // content doesn't get drawn underneath it
    Scaffold(
        topBar = { TopAppBar(title = { Text("Budget Planner") }) },
    ) { padding ->
        Column(
            modifier =
                Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize(),
        ) {
            /* ================================================================
             * ADD / EDIT CARD - WBS 1.1 (adding) / 1.2 (editing)
             * one card holds the whole form. title and button text both
             * change depending on if I'm adding new or editing existing
             * ==============================================================*/

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // switches between "Add Budget" / "Edit Budget"
                    Text(
                        text = if (isEditing) "Edit Budget" else "Add Budget",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.height(8.dp))

                    // category box. onValueChange runs on every keystroke -
                    // updates the state so the box shows what I typed, and
                    // clears the error message so it goes away as soon as
                    // I start fixing it
                    OutlinedTextField(
                        value = categoryInput,
                        onValueChange = {
                            categoryInput = it
                            categoryError = null
                        },
                        label = { Text("Category") },
                        isError = categoryError != null,
                        supportingText = { categoryError?.let { Text(it) } },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(Modifier.height(8.dp))

                    // amount box, same deal as above
                    OutlinedTextField(
                        value = amountInput,
                        onValueChange = {
                            amountInput = it
                            amountError = null
                        },
                        label = { Text("Budget amount") },
                        isError = amountError != null,
                        supportingText = { amountError?.let { Text(it) } },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(Modifier.height(12.dp))

                    // -------- SUGGESTED BUDGETS - WBS 1.3 --------
                    // one button per preset, tapping it just copies the
                    // preset into the two fields above, doesn't save
                    // anything on its own
                    Text("Suggested budgets", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (preset in suggestedPresets) {
                            OutlinedButton(onClick = {
                                categoryInput = preset.category
                                amountInput = preset.amount.toString()

                                categoryError = null
                                amountError = null
                            }) {
                                Text(preset.category)
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    // -------- BUDGETING METHOD - WBS 1.4 --------
                    // one button per method. whichever index matches
                    // selectedMethodIndex gets drawn as a solid button so
                    // it looks "picked", the rest are just outlined
                    Text("Budgeting method", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (index in budgetingMethods.indices) {
                            val method = budgetingMethods[index]
                            if (index == selectedMethodIndex) {
                                Button(onClick = { selectedMethodIndex = index }) {
                                    Text(method.displayName)
                                }
                            } else {
                                OutlinedButton(onClick = { selectedMethodIndex = index }) {
                                    Text(method.displayName)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    // show the description for whichever method is picked
                    Text(
                        text = budgetingMethods[selectedMethodIndex].description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    Spacer(Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        // this is the main button basically all my logic
                        // for this screen is inside this one onClick
                        Button(
                            onClick = {
                                // step 1: check the inputs are actually
                                // valid before I do anything else.

                                val trimmedCategory: String = categoryInput.trim()
                                val parsedAmount: Double? = amountInput.toDoubleOrNull()

                                if (trimmedCategory.isEmpty()) {
                                    categoryError = "Category can't be empty"
                                } else if (trimmedCategory.contains(FIELD_SEPARATOR)) {
                                    // blocking this because "|" is
                                    // the character I use to glue fields
                                    // together up in encodeBudget
                                    categoryError = "Category can't contain \"$FIELD_SEPARATOR\""
                                } else {
                                    categoryError = null
                                }

                                if (parsedAmount == null) {
                                    amountError = "Enter a valid number"
                                } else if (parsedAmount <= 0.0) {
                                    amountError = "Amount must be greater than 0"
                                } else {
                                    amountError = null
                                }

                                // only actually save something if both
                                // fields passed. wrapping the rest in this
                                // if instead of just stopping early since I
                                // wasn't sure how to bail out of an onClick
                                // partway through
                                if (categoryError == null && amountError == null) {
                                    val now: Long = Clock.System.now().toEpochMilliseconds()

                                    if (isEditing) {
                                        // step 2a:  editing an existing
                                        // one - WBS 1.2. grab the one I'm
                                        // editing, build a new BudgetEntry
                                        // with the new category/amount but
                                        // keep the original createdAt, then
                                        // re-encode it and drop it back in
                                        // at the same spot in the list.
                                        val original = decodeBudget(budgets[editingIndex])
                                        val updatedEntry =
                                            BudgetEntry(
                                                trimmedCategory,
                                                parsedAmount!!,
                                                original.createdAt,
                                                now,
                                            )
                                        val updated = encodeBudget(updatedEntry)

                                        // copy the list into a normal
                                        // mutable list so I can change one
                                        // spot in it, then save that back
                                        // as my new budgets list
                                        val newList = budgets.toMutableList()
                                        newList[editingIndex] = updated
                                        budgets = newList
                                    } else {
                                        // step 2b: brand new budget - WBS
                                        // 1.1. createdAt and updatedAt are
                                        // both "now" since it was just made
                                        val newEntry = BudgetEntry(trimmedCategory, parsedAmount!!, now, now)
                                        budgets = budgets + encodeBudget(newEntry)
                                    }

                                    // step 3: clear the form and stop editing
                                    categoryInput = ""
                                    amountInput = ""
                                    editingIndex = -1
                                }
                            },
                            modifier = Modifier.weight(1f), // fill whatever space is left in the row
                        ) {
                            Text(if (isEditing) "Update Budget" else "Add Budget")
                        }

                        // cancel button only shows up while I'm editing,
                        // just clears the form, doesn't touch the list at all
                        if (isEditing) {
                            OutlinedButton(
                                onClick = {
                                    categoryInput = ""
                                    amountInput = ""
                                    editingIndex = -1
                                    categoryError = null
                                    amountError = null
                                },
                            ) {
                                Text("Cancel")
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // "Your budgets" on the left, total on the right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("Your budgets", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    "Total: ${formatCurrency(runningTotal)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(Modifier.height(8.dp))

            if (budgets.isEmpty()) {
                // just so it's not a blank empty space if there's nothing yet
                Text(
                    "No budgets yet. Add one above, or tap a suggested budget to get started.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                // (dateFormat removed: formatDate() at the bottom of this
                // file does the same job in plain Kotlin)

                // LazyColumn only draws what's actually visible on screen,

                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    itemsIndexed(budgets) { index, encoded ->
                        val item = decodeBudget(encoded)

                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier =
                                    Modifier
                                        .padding(12.dp)
                                        .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.category, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        formatCurrency(item.amount),
                                        style = MaterialTheme.typography.bodyMedium,
                                    )
                                    // show "Updated..." if I've ever edited
                                    // this one, otherwise "Created..."
                                    val wasEdited = item.createdAt != item.updatedAt
                                    Text(
                                        text =
                                            if (wasEdited) {
                                                "Updated ${formatDate(item.updatedAt)}"
                                            } else {
                                                "Created ${formatDate(item.createdAt)}"
                                            },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }

                                // Edit WBS 1.2. copies this item's values
                                // back into the form and remembers the
                                // index
                                TextButton(onClick = {
                                    categoryInput = item.category
                                    amountInput = item.amount.toString()
                                    editingIndex = index
                                    categoryError = null
                                    amountError = null
                                }) {
                                    Text("Edit")
                                }

                                // Delete wasn't actually in my WBS, I just
                                // added it because it's basically free once
                                // I already had Edit working, and it makes
                                // testing way easier
                                TextButton(onClick = {
                                    val newList = budgets.toMutableList()
                                    newList.removeAt(index)
                                    budgets = newList

                                    // if I just deleted the thing I was
                                    // editing, back out of editing mode too
                                    // so the form isn't pointing at an
                                    // index that doesn't exist anymore
                                    if (editingIndex == index) {
                                        editingIndex = -1
                                        categoryInput = ""
                                        amountInput = ""
                                    }
                                }) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/* ====================================================================
* FORMATTING HELPERS (plain Kotlin, so they work on Android/desktop/web)
* These replace NumberFormat / SimpleDateFormat from the Android version.
* ==================================================================*/

// 1200.0 -> "$1,200.00"

private fun formatCurrency(amount: Double): String {
    val totalCents = round(amount * 100).toLong()
    val dollars = (totalCents / 100).toString()
    val cents = (totalCents % 100).toString().padStart(2, '0')
    val grouped =
        dollars
            .reversed()
            .chunked(3)
            .joinToString(",")
            .reversed()
    return "\$" + grouped + "." + cents
}

private val monthNames =
    listOf(
        "Jan",
        "Feb",
        "Mar",
        "Apr",
        "May",
        "Jun",
        "Jul",
        "Aug",
        "Sep",
        "Oct",
        "Nov",
        "Dec",
    )

// millis -> "Sep 30, 2:15 PM"
private fun formatDate(millis: Long): String {
    val dt =
        Instant
            .fromEpochMilliseconds(millis)
            .toLocalDateTime(TimeZone.currentSystemDefault())
    val hour12 = if (dt.hour % 12 == 0) 12 else dt.hour % 12
    val amPm = if (dt.hour < 12) "AM" else "PM"
    val minute = dt.minute.toString().padStart(2, '0')
    return "${monthNames[dt.monthNumber - 1]} ${dt.dayOfMonth}, $hour12:$minute $amPm"
}
