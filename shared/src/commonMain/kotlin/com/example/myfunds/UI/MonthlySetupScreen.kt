@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.myfunds.UI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Models.FixedExpense
import com.example.myfunds.Models.MonthlyPlan
import com.example.myfunds.Repositories.PlanRepositoryProvider
import com.example.myfunds.Utils.formatMoneyCompact
import com.example.myfunds.ViewModels.MonthlySetupViewModel
import com.example.myfunds.theme.MyFundsColors
import kotlin.time.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn

private val FixedColor = Color(0xFF7685B0)
private val SavingsColor = Color(0xFF9B7AA8)
private const val MILLIS_PER_DAY = 86_400_000L
private val MONTHS = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")

@Composable
fun MonthlySetupScreen(
    onBack: () -> Unit,
    viewModel: MonthlySetupViewModel = viewModel {
        MonthlySetupViewModel(PlanRepositoryProvider.repository)
    },
) {
    LaunchedEffect(Unit) { viewModel.load() }

    val today = remember { Clock.System.todayIn(TimeZone.currentSystemDefault()) }
    var showDatePicker by remember { mutableStateOf(false) }

    // Live preview: lenient parsing (blank/invalid = 0), amounts come from PlanCalculator only.
    val previewPlan = MonthlyPlan(
        income = PlanFormParser.parseAmount(viewModel.income) ?: 0.0,
        payday = today,
        savingsGoal = PlanFormParser.parseAmount(viewModel.savings) ?: 0.0,
        fixedExpenses = viewModel.rows.map {
            FixedExpense(it.name, PlanFormParser.parseAmount(it.amount) ?: 0.0)
        },
    )
    val summary = PlanCalculator.summarize(previewPlan, recordedSpending = 0.0, today = today)
    val savingsTooHigh = previewPlan.savingsGoal > summary.availableBalance + 0.005

    Column(Modifier.fillMaxSize().background(MyFundsColors.White)) {
        TopBar(onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // ---- Summary ----
            SummaryCard(
                flexible = summary.flexibleSpending,
                fixed = summary.fixedExpensesTotal,
                savings = previewPlan.savingsGoal,
            )
            Text(
                "An estimate based on your plan, not your bank balance.",
                style = MaterialTheme.typography.bodySmall,
                color = MyFundsColors.TextSecondary,
                modifier = Modifier.padding(start = 4.dp),
            )
            if (summary.isOverCommitted) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MyFundsColors.WarningBackground),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        "Your fixed expenses and savings are higher than your income.",
                        modifier = Modifier.padding(14.dp),
                        color = MyFundsColors.TextPrimary,
                    )
                }
            }

            // ---- Income ----
            SetupCard(Icons.Default.AccountBalanceWallet, "Income") {
                FieldLabel("Monthly income")
                MoneyField(viewModel.income, viewModel::onIncomeChange)
                HorizontalDivider(color = MyFundsColors.Divider, modifier = Modifier.padding(vertical = 14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Payday", fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
                        Text(
                            "Next monthly deposit",
                            style = MaterialTheme.typography.bodySmall,
                            color = MyFundsColors.TextSecondary,
                        )
                    }
                    OutlinedButton(
                        onClick = { showDatePicker = true },
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MyFundsColors.Border),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = MyFundsColors.SurfaceVariant,
                            contentColor = MyFundsColors.TextPrimary,
                        ),
                    ) {
                        Icon(Icons.Default.CalendarToday, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(paydayLabel(viewModel.payday), fontWeight = FontWeight.Bold)
                    }
                }
            }

            // ---- Fixed expenses ----
            SetupCard(Icons.Default.Receipt, "Fixed expenses") {
                viewModel.rows.forEachIndexed { index, row ->
                    key(row.id) {
                        if (index > 0) HorizontalDivider(color = MyFundsColors.Divider)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            SlimField(
                                value = row.name,
                                onValueChange = { viewModel.onExpenseNameChange(row.id, it) },
                                placeholder = "Expense name",
                                modifier = Modifier.weight(1f),
                            )
                            SlimField(
                                value = row.amount,
                                onValueChange = { viewModel.onExpenseAmountChange(row.id, it) },
                                placeholder = "0",
                                prefix = "\$",
                                bold = true,
                                keyboardType = KeyboardType.Decimal,
                                modifier = Modifier.width(112.dp),
                            )
                            IconButton(onClick = { viewModel.removeExpense(row.id) }) {
                                Icon(
                                    Icons.Default.DeleteOutline,
                                    contentDescription = "Delete expense",
                                    tint = MyFundsColors.TextDisabled,
                                )
                            }
                        }
                    }
                }
                TextButton(onClick = viewModel::addExpense) {
                    Box(
                        modifier = Modifier.size(32.dp).clip(RoundedCornerShape(10.dp)).background(MyFundsColors.TealLight),
                        contentAlignment = Alignment.Center,
                    ) { Icon(Icons.Default.Add, contentDescription = null, tint = MyFundsColors.TextPrimary, modifier = Modifier.size(18.dp)) }
                    Spacer(Modifier.width(10.dp))
                    Text("Add fixed expense", fontWeight = FontWeight.Bold, color = MyFundsColors.TealDark)
                }
                Surface(
                    color = MyFundsColors.SuccessBackground,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                ) {
                    Row(Modifier.padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("Total fixed expenses", fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary, modifier = Modifier.weight(1f))
                        Text(
                            formatMoneyCompact(summary.fixedExpensesTotal),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium,
                            color = MyFundsColors.Success,
                        )
                    }
                }
            }

            // ---- Savings goal ----
            SetupCard(Icons.Default.Savings, "Savings goal") {
                FieldLabel("Monthly savings amount")
                MoneyField(viewModel.savings, viewModel::onSavingsChange, isError = savingsTooHigh)
                Text(
                    "Cannot exceed income minus fixed expenses",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (savingsTooHigh) MyFundsColors.Error else MyFundsColors.TextSecondary,
                    modifier = Modifier.padding(start = 4.dp, top = 8.dp),
                )
            }

            // ---- Flexible estimates (optional) ----
            SetupCard(Icons.Default.AutoAwesome, "Flexible estimates", suffix = " (optional)") {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Column(Modifier.weight(1f)) {
                        FieldLabel("Groceries")
                        MoneyField(viewModel.groceries, viewModel::onGroceriesChange)
                    }
                    Column(Modifier.weight(1f)) {
                        FieldLabel("Entertainment")
                        MoneyField(viewModel.entertainment, viewModel::onEntertainmentChange)
                    }
                }
            }
        }

        // ---- Bottom bar ----
        HorizontalDivider(color = MyFundsColors.Divider)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MyFundsColors.White)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (viewModel.errors.isNotEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MyFundsColors.ErrorBackground),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                ) {
                    Column(
                        Modifier.heightIn(max = 110.dp).verticalScroll(rememberScrollState()).padding(12.dp)
                    ) {
                        viewModel.errors.forEach { Text(it, color = MyFundsColors.TextPrimary, style = MaterialTheme.typography.bodySmall) }
                    }
                }
            }
            if (viewModel.saved) {
                Text(
                    "Plan saved!",
                    color = MyFundsColors.Success,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp),
                )
            }
            Button(
                onClick = viewModel::save,
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MyFundsColors.Teal,
                    contentColor = MyFundsColors.TextPrimary,
                ),
                modifier = Modifier.fillMaxWidth().height(56.dp),
            ) { Text("Save plan", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }
            TextButton(onClick = viewModel::discard) {
                Text("Discard changes", fontWeight = FontWeight.Bold, color = MyFundsColors.TextSecondary)
            }
        }
    }

    if (showDatePicker) {
        val initial = runCatching { LocalDate.parse(viewModel.payday.trim()) }.getOrNull()
        val state = rememberDatePickerState(
            initialSelectedDateMillis = initial?.let { it.toEpochDays() * MILLIS_PER_DAY },
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let { millis ->
                        val date = LocalDate(1970, 1, 1).plus(millis / MILLIS_PER_DAY, DateTimeUnit.DAY)
                        viewModel.onPaydayChange(date.toString())
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text("Cancel") } },
        ) { DatePicker(state = state) }
    }
}

private fun paydayLabel(iso: String): String {
    val parts = iso.trim().split("-")
    if (parts.size != 3) return "Select date"
    val month = parts[1].toIntOrNull()?.let { MONTHS.getOrNull(it - 1) } ?: return "Select date"
    val day = parts[2].toIntOrNull() ?: return "Select date"
    return "$month $day"
}

@Composable
private fun TopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().background(MyFundsColors.White).padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MyFundsColors.TextPrimary)
        }
        Text(
            "Monthly Setup",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MyFundsColors.TextPrimary,
        )
        Spacer(Modifier.width(48.dp))
    }
    HorizontalDivider(color = MyFundsColors.Divider)
}

@Composable
private fun SummaryCard(flexible: Double, fixed: Double, savings: Double) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Brush.linearGradient(listOf(MyFundsColors.Periwinkle, MyFundsColors.Lavender)))
            .padding(20.dp),
    ) {
        Column {
            Text(
                "Flexible spending available",
                style = MaterialTheme.typography.titleMedium,
                color = MyFundsColors.TextSecondary,
            )
            Text(
                formatMoneyCompact(flexible),
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MyFundsColors.TextPrimary,
            )
            Spacer(Modifier.height(14.dp))
            SegmentBar(fixed, savings, flexible)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                LegendItem(FixedColor, "Fixed", fixed)
                LegendItem(SavingsColor, "Savings", savings)
                LegendItem(MyFundsColors.Teal, "Flexible", flexible)
            }
        }
    }
}

@Composable
private fun SegmentBar(fixed: Double, savings: Double, flexible: Double) {
    val segments = listOf(
        FixedColor to fixed.coerceAtLeast(0.0),
        SavingsColor to savings.coerceAtLeast(0.0),
        MyFundsColors.Teal to flexible.coerceAtLeast(0.0),
    ).filter { it.second > 0.0 }

    Row(
        modifier = Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(50)),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        if (segments.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxHeight().background(Color.White.copy(alpha = 0.5f)))
        } else {
            segments.forEach { (color, value) ->
                Box(Modifier.weight(value.toFloat()).fillMaxHeight().background(color))
            }
        }
    }
}

@Composable
private fun LegendItem(color: Color, label: String, amount: Double) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(10.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(6.dp))
        Text(
            "$label ${formatMoneyCompact(amount)}",
            fontWeight = FontWeight.Bold,
            color = MyFundsColors.TextPrimary,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

@Composable
private fun SetupCard(
    icon: ImageVector,
    title: String,
    suffix: String? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MyFundsColors.White),
        border = BorderStroke(1.dp, MyFundsColors.Border),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)).background(MyFundsColors.IconBackground),
                    contentAlignment = Alignment.Center,
                ) { Icon(icon, contentDescription = null, tint = MyFundsColors.TextPrimary) }
                Spacer(Modifier.width(14.dp))
                Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
                if (suffix != null) {
                    Text(suffix, style = MaterialTheme.typography.bodyMedium, color = MyFundsColors.TextSecondary)
                }
            }
            Spacer(Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
private fun FieldLabel(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold,
        color = MyFundsColors.TextSecondary,
        modifier = Modifier.padding(start = 4.dp, bottom = 6.dp),
    )
}

@Composable
private fun MoneyField(value: String, onValueChange: (String) -> Unit, isError: Boolean = false) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        prefix = { Text("\$", fontWeight = FontWeight.Bold, color = MyFundsColors.TextSecondary) },
        singleLine = true,
        isError = isError,
        shape = RoundedCornerShape(20.dp),
        textStyle = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = MyFundsColors.Border,
            focusedBorderColor = MyFundsColors.Teal,
        ),
        modifier = Modifier.fillMaxWidth(),
    )
}

/** Borderless field so fixed-expense rows look like list lines. */
@Composable
private fun SlimField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    prefix: String? = null,
    bold: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = MyFundsColors.TextDisabled) },
        prefix = prefix?.let { { Text(it, fontWeight = FontWeight.Bold) } },
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            textAlign = if (bold) TextAlign.End else TextAlign.Start,
        ),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = MyFundsColors.Teal,
        ),
        modifier = modifier,
    )
}