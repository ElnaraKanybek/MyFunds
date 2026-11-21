
package com.example.myfunds.UI

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import myfunds.shared.generated.resources.Res
import myfunds.shared.generated.resources.tip
import myfunds.shared.generated.resources.budget
import myfunds.shared.generated.resources.needs
import myfunds.shared.generated.resources.methods
import myfunds.shared.generated.resources.overspending
import org.jetbrains.compose.resources.painterResource
import com.example.myfunds.Composables.GuideCard
import com.example.myfunds.theme.MyFundsColors
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import rememberResultResponder

@Composable
    fun BudgetingGuideScreen(
    ) {
        val sendResultAndClose = rememberResultResponder()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // =====================================
            // SCREEN HEADER
            // =====================================

            Text(
                text = "Budgeting Guide",
                style = MaterialTheme.typography.headlineMedium,
                color = MyFundsColors.TextPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Small steps toward smarter money habits.",
                style = MaterialTheme.typography.bodyMedium,
                color = MyFundsColors.TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(20.dp))

            // =====================================
            // CARD 1: TIP OF THE DAY
            // =====================================

            GuideCard(
                title = "Tip of the Day",
                subtitle = "Plan before you spend.",
                icon = painterResource(Res.drawable.tip),
                details = "Before making a purchase, check your remaining budget and upcoming bills. Set a weekly spending limit for non-essential purchases. For example, if you have $200 left for flexible spending and four weeks remaining, aim to spend around $50 per week.",
                backgroundColor = MyFundsColors.SuccessBackground
            )

            Spacer(Modifier.height(14.dp))

            // =====================================
            // CARD 2: BUDGETING BASICS
            // =====================================

            GuideCard(
                title = "Budgeting Basics",
                subtitle = "Understand your income and expenses.",
                icon = painterResource(Res.drawable.budget),
                details = "A budget is a plan for managing your money. Start by identifying your income, fixed expenses, variable expenses, and savings. Fixed expenses include rent and phone bills, while variable expenses include groceries, restaurants, and entertainment. Subtract your planned expenses and savings from your income to see what remains.",
                backgroundColor = MyFundsColors.LavenderLight
            )

            Spacer(Modifier.height(14.dp))

            // =====================================
            // CARD 3: BUDGETING METHODS
            // =====================================

            GuideCard(
                title = "Budgeting Methods",
                subtitle = "Find a method that works for you.",
                icon = painterResource(Res.drawable.methods),
                details = "The 50/30/20 rule divides your after-tax income into 50% for needs, 30% for wants, and 20% for savings and debt repayment. Another option is zero-based budgeting, where every dollar is assigned a purpose. For example, with $1,500 monthly income, the 50/30/20 method allocates $750 to needs, $450 to wants, and $300 to savings and debt repayment.",
                backgroundColor = MyFundsColors.PeriwinkleLight
            )

            Spacer(Modifier.height(14.dp))

            // =====================================
            // CARD 4: NEEDS VS. WANTS
            // =====================================

            GuideCard(
                title = "Needs vs. Wants",
                subtitle = "Learn to prioritize your spending.",
                icon = painterResource(Res.drawable.needs),
                details = "Needs are essential expenses such as rent, groceries, transportation, and basic utilities. Wants are non-essential purchases such as takeout, entertainment, and new clothes you do not urgently need. Before buying something, ask yourself whether it is necessary and whether it fits your available budget.",
                backgroundColor = MyFundsColors.LavenderLight
            )

            Spacer(Modifier.height(14.dp))

            // =====================================
            // CARD 5: AVOID OVERSPENDING
            // =====================================

            GuideCard(
                title = "Avoid Overspending",
                subtitle = "Take control of your spending habits.",
                icon = painterResource(Res.drawable.overspending),
                details = "Impulse purchases, emotional spending, social pressure, and unused subscriptions can affect your budget. Track your purchases, review your subscriptions, and use the 24-hour rule before buying non-essential items. For example, buying a $7 coffee five times a week costs $35 weekly, or approximately $140 over four weeks.",
                backgroundColor = MyFundsColors.TealLight
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    sendResultAndClose("Budgeting Guide opened successfully!")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Return to MyFunds Launcher")
            }
        }
    }
