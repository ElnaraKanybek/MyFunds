package com.example.myfunds.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Calculation.ExpenseRow
import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Models.MonthlyPlan
import com.example.myfunds.Repositories.PlanRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class MonthlySetupViewModel(private val repository: PlanRepository) : ViewModel() {

    var income by mutableStateOf("")
        private set
    /** ISO date text such as "2026-11-15", or "" when not chosen yet. */
    var payday by mutableStateOf("")
        private set
    var savings by mutableStateOf("")
        private set
    var groceries by mutableStateOf("")
        private set
    var entertainment by mutableStateOf("")
        private set
    var rows by mutableStateOf(listOf<ExpenseRow>())
        private set
    var errors by mutableStateOf(listOf<String>())
        private set
    var saved by mutableStateOf(false)
        private set

    private var nextId = 0

    /** Loads the saved plan into the form (also used by Discard). */
    fun load() {
        viewModelScope.launch {
            try {
                fill(repository.getPlan())
                errors = emptyList()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not load your plan: ${e.message ?: "unknown error"}")
            }
            saved = false
        }
    }

    private fun fill(plan: MonthlyPlan?) {
        income = plan?.income?.let(::text) ?: ""
        payday = plan?.payday?.toString() ?: ""
        savings = plan?.savingsGoal?.let(::text) ?: ""
        groceries = plan?.groceriesEstimate?.let(::text) ?: ""
        entertainment = plan?.entertainmentEstimate?.let(::text) ?: ""
        rows = plan?.fixedExpenses?.map { ExpenseRow(nextId++, it.name, text(it.amount)) } ?: emptyList()
    }

    private fun text(value: Double) =
        if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()

    private fun edited() { saved = false }

    fun onIncomeChange(value: String) { income = value; edited() }
    fun onPaydayChange(value: String) { payday = value; edited() }
    fun onSavingsChange(value: String) { savings = value; edited() }
    fun onGroceriesChange(value: String) { groceries = value; edited() }
    fun onEntertainmentChange(value: String) { entertainment = value; edited() }

    fun addExpense() { rows = rows + ExpenseRow(nextId++); edited() }
    fun removeExpense(id: Int) { rows = rows.filterNot { it.id == id }; edited() }
    fun onExpenseNameChange(id: Int, name: String) {
        rows = rows.map { if (it.id == id) it.copy(name = name) else it }; edited()
    }
    fun onExpenseAmountChange(id: Int, amount: String) {
        rows = rows.map { if (it.id == id) it.copy(amount = amount) else it }; edited()
    }

    fun save() {
        val result = PlanFormParser.parse(income, payday, savings, rows, groceries, entertainment)
        errors = result.errors
        val plan = result.plan ?: run { saved = false; return }
        viewModelScope.launch {
            try {
                repository.savePlan(plan)
                saved = true
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errors = listOf("Could not save your plan: ${e.message ?: "unknown error"}")
                saved = false
            }
        }
    }

    fun discard() = load()
}