package com.example.myfunds.Calculation
//AI MARIYA
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Utils.formatMoney

/** One category whose budget would change. */
data class RebalanceChange(val category: String, val oldBudget: Double, val newBudget: Double)

/** The suggestion shown to the user. Nothing is saved until the user accepts it. */
data class RebalanceResult(
    val proposed: List<CategoryBudget>,   // the full list of budgets after the change
    val changes: List<RebalanceChange>,   // only the categories that change
    val shortBy: Double,                  // money that could NOT be found (0 = everything is covered)
    val message: String
)

/**
 * Smart Budget Rebalancer (our AI level-up). It is a normal algorithm, no AI service.
 *
 * Idea: some categories are over budget. We cover them with
 *   1) money that is not assigned to any category yet, then
 *   2) money taken from the other categories that have room to give.
 * Rules:
 *   - A locked category is never changed.
 *   - A category never goes below what is already spent in it.
 *   - A category never goes below 50% of its current budget (the minimum floor).
 *   - Money is taken in proportion to how much room each category has.
 * All math is done in cents (whole numbers) so rounding never loses a cent.
 */
object BudgetRebalancer {

    private fun toCents(amount: Double): Long = kotlin.math.round(amount * 100).toLong()

    /** Room a category has to give: budget minus the larger of "spent" and "50% floor". */
    private fun room(b: CategoryBudget): Long {
        val budget = toCents(b.budgeted)
        val lowest = maxOf(toCents(b.spent), budget / 2)
        return maxOf(0L, budget - lowest)
    }

    fun rebalance(budgets: List<CategoryBudget>, flexibleSpending: Double): RebalanceResult {
        // Step 1: which unlocked categories are over budget, and by how much?
        val receivers = budgets.filter { !it.locked && toCents(it.spent) > toCents(it.budgeted) }
        val overage = receivers.associate { it.category to toCents(it.spent) - toCents(it.budgeted) }
        val needed = overage.values.sum()

        if (needed == 0L) {
            return RebalanceResult(budgets, emptyList(), 0.0, "No unlocked category is over its budget.")
        }

        // Step 2: use the money that is not assigned to a category yet
        val unassigned = maxOf(0L, toCents(flexibleSpending) - budgets.sumOf { toCents(it.budgeted) })
        val fromUnassigned = minOf(unassigned, needed)
        val stillNeeded = needed - fromUnassigned

        // Step 3: take the rest from unlocked categories that are not over budget
        val donors = budgets.filter { !it.locked && it.category !in overage }
        val roomOf = donors.associate { it.category to room(it) }
        val totalRoom = roomOf.values.sum()
        val taken = minOf(stillNeeded, totalRoom)
        val cuts = takeFromDonors(donors, roomOf, totalRoom, taken)

        // Step 4: give the money we found to the over-budget categories (biggest overage first)
        var left = fromUnassigned + taken
        val raises = mutableMapOf<String, Long>()
        for (r in receivers.sortedByDescending { overage[it.category] }) {
            val add = minOf(overage[r.category] ?: 0L, left)
            raises[r.category] = add
            left -= add
        }

        return buildResult(budgets, cuts, raises, needed - fromUnassigned - taken, fromUnassigned)
    }

    // Splits "taken" between the donors in proportion to their room.
    // Whole-cent division can leave a few cents over, so those are handed out one by one.
    private fun takeFromDonors(
        donors: List<CategoryBudget>,
        roomOf: Map<String, Long>,
        totalRoom: Long,
        taken: Long
    ): Map<String, Long> {
        if (totalRoom == 0L || taken == 0L) return emptyMap()

        val cuts = donors.associate { it.category to (taken * (roomOf[it.category] ?: 0L)) / totalRoom }.toMutableMap()
        var remainder = taken - cuts.values.sum()

        val byRoomDescending = donors.sortedByDescending { roomOf[it.category] }
        while (remainder > 0) {
            for (d in byRoomDescending) {
                if (remainder > 0 && (cuts[d.category] ?: 0L) < (roomOf[d.category] ?: 0L)) {
                    cuts[d.category] = (cuts[d.category] ?: 0L) + 1
                    remainder--
                }
            }
        }
        return cuts
    }

    private fun buildResult(
        budgets: List<CategoryBudget>,
        cuts: Map<String, Long>,
        raises: Map<String, Long>,
        shortCents: Long,
        fromUnassigned: Long
    ): RebalanceResult {
        val proposed = budgets.map {
            val change = (raises[it.category] ?: 0L) - (cuts[it.category] ?: 0L)
            it.copy(budgeted = (toCents(it.budgeted) + change) / 100.0)
        }
        val changes = budgets.zip(proposed)
            .filter { (old, new) -> old.budgeted != new.budgeted }
            .map { (old, new) -> RebalanceChange(old.category, old.budgeted, new.budgeted) }

        val short = shortCents / 100.0
        val message = if (shortCents > 0) {
            "Not enough room to cover everything. You are still ${formatMoney(short)} short. " +
                "Unlock a category, raise your income, or lower your savings goal."
        } else if (fromUnassigned > 0) {
            "Covered with your unassigned money and by moving money between categories."
        } else {
            "Covered by moving money between your unlocked categories."
        }
        return RebalanceResult(proposed, changes, short, message)
    }
}
