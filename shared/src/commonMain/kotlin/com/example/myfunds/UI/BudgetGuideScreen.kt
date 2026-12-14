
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
import myfunds.shared.generated.resources.treat_yourself
import myfunds.shared.generated.resources.investing
import myfunds.shared.generated.resources.emergency_fund
import org.jetbrains.compose.resources.painterResource
import com.example.myfunds.Composables.GuideCard
import com.example.myfunds.theme.MyFundsColors
import androidx.compose.material3.Button
import rememberResultResponder


/**
 * Displays the Budgeting Guide screen.
 *
 * Provides users with educational tips to help them develop
 * better financial habits and manage their money.
 *
 * The screen contains eight guide topics:
 * - Tip of the Day
 * - Budgeting Basics
 * - Budgeting Methods
 * - Needs vs. Wants
 * - Avoid Overspending
 * - Emergency Fund
 * - Investing Basics
 * - When to Treat Yourself
 *
 * Each topic is displayed using the reusable GuideCard component,
 * with an illustration, title, subtitle, description, and background color.
 *
 * AI Contribution: 30%.
 * AI assistance was used to refactor the original screen,
 * shorten the descriptions, and add the three new guide topics.
 * AI also assisted with generating the unique icons for the budgeting guide.
 *
 * By:Youana
 */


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

        // SCREEN HEADER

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

        // CARD 1: TIP OF THE DAY

        GuideCard(
            title = "Tip of the Day",
            subtitle = "Plan before you spend.",
            icon = painterResource(Res.drawable.tip),
            details = "Before making a purchase, check your remaining budget and upcoming bills. Set a weekly spending limit for non-essential purchases. This helps you avoid spending too much before your next payday.",
            backgroundColor = MyFundsColors.SuccessBackground
        )

        Spacer(Modifier.height(14.dp))

        // CARD 2: BUDGETING BASICS

        GuideCard(
            title = "Budgeting Basics",
            subtitle = "Understand your income and expenses.",
            icon = painterResource(Res.drawable.budget),
            details = "A budget helps you manage your income and expenses. Start by identifying your fixed expenses, variable expenses, and savings. Subtract these amounts from your income to understand how much money remains.",
            backgroundColor = MyFundsColors.LavenderLight
        )

        Spacer(Modifier.height(14.dp))

        // CARD 3: BUDGETING METHODS

        GuideCard(
            title = "Budgeting Methods",
            subtitle = "Find a method that works for you.",
            icon = painterResource(Res.drawable.methods),
            details = "Try the 50/30/20 rule to organize your income. Allocate 50% to needs, 30% to wants, and 20% to savings and debt repayment. You can also try zero-based budgeting, where every dollar has a purpose.",
            backgroundColor = MyFundsColors.PeriwinkleLight
        )

        Spacer(Modifier.height(14.dp))

        // CARD 4: NEEDS VS. WANTS

        GuideCard(
            title = "Needs vs. Wants",
            subtitle = "Learn to prioritize your spending.",
            icon = painterResource(Res.drawable.needs),
            details = "Needs include essential expenses such as rent, groceries, and transportation. Wants include non-essential purchases such as takeout and entertainment. Prioritize your needs before spending on wants.",
            backgroundColor = MyFundsColors.LavenderLight
        )

        Spacer(Modifier.height(14.dp))

        // CARD 5: AVOID OVERSPENDING

        GuideCard(
            title = "Avoid Overspending",
            subtitle = "Take control of your spending habits.",
            icon = painterResource(Res.drawable.overspending),
            details = "Impulse purchases and unused subscriptions can affect your budget. Track your spending and review your subscriptions regularly. Try waiting 24 hours before making non-essential purchases.",
            backgroundColor = MyFundsColors.TealLight
        )

        Spacer(Modifier.height(14.dp))

        // CARD 6: EMERGENCY FUND

        GuideCard(
            title = "Emergency Fund",
            subtitle = "Prepare for unexpected expenses.",
            icon = painterResource(Res.drawable.emergency_fund),
            details = "An emergency fund helps cover unexpected expenses such as car repairs or urgent bills. Start by saving a small amount regularly. Gradually work toward saving three to six months of essential expenses.",
            backgroundColor = MyFundsColors.SuccessBackground
        )

        Spacer(Modifier.height(14.dp))

        // CARD 7: INVESTING BASICS

        GuideCard(
            title = "Investing Basics",
            subtitle = "Learn how to grow your money.",
            icon = painterResource(Res.drawable.investing),
            details = "Investing can help grow your money over time. Learn about options such as stocks, bonds, and diversified funds. Understand the risks and fees before investing, and consider your financial goals.",
            backgroundColor = MyFundsColors.PeriwinkleLight
        )

        Spacer(Modifier.height(14.dp))

        // CARD 8: WHEN TO TREAT YOURSELF

        GuideCard(
            title = "When to Treat Yourself",
            subtitle = "Enjoy spending responsibly.",
            icon = painterResource(Res.drawable.treat_yourself),
            details = "Treating yourself is okay when your essential expenses and savings commitments are covered. Set aside a small amount in your budget for entertainment and personal purchases. If something does not fit your budget, consider waiting until you can afford it.",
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

