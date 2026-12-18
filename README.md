# PROJECT NAME: MyFunds

## Team Members

- Elnara Kanybek
- Mariya Benlazrek
- Youana Beshay

---

## Goal

MyFunds is a budgeting application designed to help students manage their finances, organize their expenses, and develop better saving habits.

The application provides students with tools to:

- Create and manage monthly budgets based on their income, expenses, and savings goals.
- View a financial dashboard showing their planned income, fixed expenses, available balance, flexible spending, and remaining budget.
- Divide flexible spending into categories and monitor expenses using visual progress bars.
- Calculate how much money they can safely spend each day.
- Evaluate potential purchases before spending through the Can I Afford It? feature.
- Manage potential purchases through a personal wishlist.
- Receive intelligent financial recommendations and identify potential financial risks.
- Improve their financial habits through budgeting education and the No-Spend Challenge.

MyFunds aims to make financial planning simpler and help students make informed spending decisions.

---

## Why We Built This

As students, we know how hard it is to manage money while juggling school, part-time jobs and everyday expenses. Most budgeting apps are built for adults with steady salaries, not for students whose income changes from month to month. We wanted something that answers the questions students actually ask: *How much can I spend today? Can I afford this right now? When will I be able to?*

So we built the app we wished we had. MyFunds turns your income, fixed expenses and savings goals into a simple daily spending limit. It checks purchases before you make them, and it helps you build better habits through challenges and quick budgeting tips.

---
---

## Quick-start

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable).
- JDK 17 (the JetBrains Runtime bundled with Android Studio works).
- Android SDK (installed through Android Studio).
- Git.

### Build and run from source

1. **Clone the repository**

```bash
git clone https://github.com/ElnaraKanybek/MyFunds.git
cd MyFunds
```

2. **Open the project** in Android Studio (**File → Open** → select the root folder) and wait for the Gradle sync to finish.

   If `local.properties` is missing, Android Studio creates it with your SDK path (`sdk.dir=...`).

3. **Run the Android app**

   In Android Studio, select the `androidApp` run configuration, pick an emulator or a connected device, and click **Run**.

### Check your code style (required before opening a PR)

```bash
./gradlew ktlintFormat   # Auto-fix style issues
./gradlew ktlintCheck    # Verify code formatting
```

---

# Features and Application Screens

## 1. Landing Page

![Landing page](./assets/images/landing-page-screen.png)

The landing page provides users with access to the main application features through a centralized navigation menu.

Available navigation options:

- Profile
- Monthly Setup
- Budget
- Dashboard
- Can I Afford It?
- No-Spend Challenge
- Budgeting Guide
- About Us

The application uses a consistent pastel-inspired design across its screens, with individual navigation buttons for easy access to each feature.

## 2. Profile

![Profile screen](./assets/images/profile-page-screen.png)

Allows users to manage their personal account information.

Profile fields include:

- Full name (required).
- Email address (required).
- Phone number (optional).

Users can view and update their personal information. The Profile screen also provides access to account settings and the Sign Out option.

## 3. Monthly Setup

![Monthly Setup screen](./assets/images/monthly-setup-screen.png)

Allows users to organize their monthly financial information and establish a financial plan.

Features include:

- Monthly income.
- Next payday.
- Monthly savings goal.
- Fixed expenses list.
- Ability to add and remove fixed expenses.
- Financial summary showing fixed expenses, savings, and flexible spending.
- Save and Discard options.

The information entered is used by other application screens to calculate the user's available spending and remaining budget.

The monthly financial plan acts as the foundation for the Dashboard, Budget, and Can I Afford It? features.

## 4. Budget

![Budget screen](./assets/images/budget-screen.png)

Provides an overview of the user's monthly spending categories and budget allocation.

Features include:

- Monthly budget.
- Amount spent.
- Amount remaining.
- Spending categories:
  - Food.
  - School.
  - Transportation.
  - Entertainment.
  - Shopping.
  - Bills.
- Progress bars to visually represent budget usage.
- Spending warnings when category limits are reached or exceeded.

The Budget screen helps users monitor their expenses, understand their spending habits, and avoid overspending.

### Smart Budget Rebalancer (AI Level-Up)

The Smart Budget Rebalancer helps users work toward a higher monthly savings goal by suggesting adjustments to their spending categories.

Features include:

- Entering a new monthly savings goal.
- Locking categories that should remain unchanged.
- Maintaining minimum budget allocations for each category.
- Automatically calculating suggested reductions across unlocked categories.
- Displaying the original and proposed category amounts.
- Providing explanations for suggested changes.
- Allowing users to accept or discard proposed adjustments.

The rebalancer creates a proposal rather than immediately changing the user's financial plan. Changes are applied only after the user accepts the proposal.

## 5. Dashboard

![Dashboard screen](./assets/images/dashboard-screen.png)

Provides an overview of the user's financial situation and summarizes important budgeting information in one place.

Features include:

- Available balance.
- Remaining monthly budget.
- Planned income.
- Fixed expenses.
- Flexible spending.
- Safe to spend today.
- Visual progress indicator for remaining budget.
- Over-budget warnings when spending exceeds the available amount.

The Dashboard uses information from the user's saved monthly financial plan.

Financial calculations are updated when the monthly plan or recorded spending changes, helping users maintain an accurate overview of their finances.

If the user has not completed Monthly Setup, the Dashboard prompts them to create a financial plan.

## 6. Can I Afford It? – Smart Purchase Checker

![Can I Afford It screen](./assets/images/can-I-afford-it-screen.png)

Helps students make informed purchasing decisions by evaluating whether a potential purchase fits within their available spending money and planned budget.

### Purchase Information

Users can enter:

- Item name.
- Purchase price.
- Purchase category.
- Purchase type (one-time or recurring).
- Purchase priority (essential, important, or optional).

Users select **Check Purchase** to evaluate the potential purchase against their saved financial plan.

### Category-Aware Purchase Validation

The application checks the purchase against:

- Overall available spending.
- Remaining budget allocated to the selected category.

The application displays appropriate affordability statuses:

- Comfortable.
- Tight.
- Over Budget.
- Category Budget Exceeded.

This helps users understand whether a purchase fits within their overall financial plan and individual category limits.

### Purchase Impact Calculation

The application calculates the potential financial impact of a purchase.

Information displayed includes:

- Available spending.
- Remaining category budget.
- Safe to spend today.
- Projected remaining spending.
- Percentage of available spending used.

A before-and-after comparison helps users understand how purchasing an item could affect their financial situation.

### When Can I Afford It?

If a purchase is currently unaffordable, the application estimates when the user may be able to afford it.

Features include:

- Estimated purchase affordability date.
- Consideration of upcoming income and payday schedules.
- Consideration of planned expenses.
- Suggested daily or weekly savings contributions.

This helps students plan larger purchases instead of spending money they cannot currently afford.

### Wishlist Management

Users can save potential purchases to a personal wishlist.

Features include:

- Save potential purchases.
- Store item names and prices.
- Assign purchase categories and priorities.
- Set optional target purchase dates.
- View saved items and their current affordability statuses.
- Manage previously saved purchases.

Users can also select **I Bought It!** to record a completed purchase.

The completed purchase is recorded as a spending transaction under the selected category, updating the relevant category budget and financial information displayed on the Dashboard and Budget screens.

### MyFunds Smart Financial Intelligence (AI Level-Up)

MyFunds Smart Financial Intelligence is an intelligent financial analysis and decision-support system designed to help students better manage their finances.

Instead of functioning as a traditional AI chatbot, the feature uses a structured, rule-based decision engine implemented in Kotlin.

It analyzes financial information, identifies potential financial problems, predicts future financial outcomes, and generates personalized recommendations.

The system uses the application's existing financial information, historical spending records, financial calculations, decision rules, and risk-scoring mechanisms.

Its main capabilities include:

**1. Spending Pattern Detection**

- Analyzes historical spending records.
- Identifies unusual spending activity.
- Detects recurring overspending.
- Identifies categories where students consistently exceed their planned budgets.

**2. Predictive Financial Analysis**

- Estimates projected end-of-month financial balances.
- Identifies potential budget overruns.
- Warns users when projected spending may exceed available financial resources.

**3. Automatic Budget Optimization**

- Analyzes existing category allocations.
- Recommends how to redistribute available budget amounts.
- Respects locked categories and minimum allocation requirements.
- Considers financial constraints when calculating adjustments.

**4. Goal Achievement Prediction**

- Evaluates current savings progress.
- Considers contribution history and remaining savings targets.
- Estimates whether financial goals can be achieved by their target dates.
- Suggests adjustments to savings contributions when necessary.

**5. Personalized Financial Recommendations**

- Evaluates multiple financial indicators and conditions.
- Uses weighted risk scores to prioritize recommendations.
- Provides guidance based on the user's financial situation.
- Explains potential financial impacts.

**6. Intelligent Financial Alerts**

- Identifies unusual spending increases.
- Monitors approaching category limits.
- Detects negative projected balances.
- Identifies savings goals that are falling behind schedule.
- Provides contextual alerts with explanations and suggested actions.

### Technical Implementation

The Smart Financial Intelligence system is developed in Kotlin using a modular `SmartFinancialEngine`.

Its specialized components include:

- `SpendingPatternAnalyzer`
- `FinancialRiskDetector`
- `BudgetOptimizationEngine`
- `GoalPredictionEngine`
- `RecommendationEngine`
- `FinancialAlertEngine`

The system uses structured financial rules, historical data analysis, forecasting algorithms, weighted risk scoring, and deterministic business logic.

It retrieves financial information from the application's existing data sources, including Supabase, and integrates with the existing budgeting and financial calculation components.

The system operates through its Kotlin decision engine and does not require an external AI API.

## 7. No-Spend Challenge

![No Spending Challenge screen](./assets/images/no-spending-challenge-screen.png)

The No-Spend Challenge encourages users to develop healthier financial habits by reducing unnecessary purchases.

Users can choose between three challenge durations:

- 7 days.
- 14 days.
- 30 days.

Features include:

- Track challenge progress.
- Record completed days.
- Record days when users make unnecessary purchases (slips).
- Monitor current spending streaks.
- View overall challenge progress.
- Earn badges for reaching milestones and completing challenges.

The challenge helps students become more aware of their spending habits, control unnecessary purchases, and develop better saving habits.

## 8. Budgeting Guide

![Budgeting Guide screen](./assets/images/budgeting-guide-screen.png)

Provides educational information to help students develop better financial habits and understand budgeting concepts.

The screen contains five educational cards:

- **Tip of the Day:** Provides practical advice about planning purchases and setting weekly spending limits.
- **Budgeting Basics:** Explains income, fixed expenses, variable expenses, and savings.
- **Budgeting Methods:** Introduces the 50/30/20 budgeting rule and zero-based budgeting.
- **Needs vs. Wants:** Explains the difference between essential and non-essential purchases.
- **Avoid Overspending:** Provides strategies to manage impulse purchases, track spending, and control unnecessary expenses.
- So much more tips and tricks!

Each card includes an illustration, a short introduction, and educational information.

## 9. About Us

![About Us Team](./assets/images/about-us-screen
.png)

The About Us screen introduces the MyFunds application and its development team.

It provides information about:

- **Why MyFunds?:** Explains the motivation behind creating the application and how it helps students manage their finances.
- **Our Team:** Introduces the three Computer Technology students at John Abbott College who developed MyFunds:
  - Mariya Benlazrek.
  - Elnara Kanybek.
  - Youana Beshay.
- **What You Can Do:** Highlights the main application features, including monthly financial planning, budget management, expense monitoring, and purchase checking.

The team illustration adds a visual element to the About Us screen and introduces the people behind the project.

---

# App Navigation

![App Navigation screen](./assets/images/app-navigation-screen.png)

The application uses a centralized navigation system to allow users to access its different screens.

The main navigation is managed through the `AppNavigation` composable, which determines which screen is displayed based on the user's selection.

The landing page provides navigation to:

- Profile.
- Monthly Setup.
- Budget.
- Dashboard.
- Can I Afford It?
- No-Spend Challenge.
- Budgeting Guide.
- About Us.

Users can return to the landing page through the Back buttons available on the respective screens.

The application also provides a Sign Out option through the landing page and Profile screen.

---

# Application Theme and Design

MyFunds uses a shared pastel-inspired design system to maintain a consistent appearance throughout the application.

The theme includes the following colors:

- **Teal:** Primary application color.
- **Lavender:** Secondary accent color.
- **Periwinkle Blue:** Additional accent color.
- **Soft Mint:** Background and card accents.
- **Dark Text:** Used for readable headings and descriptions.
- **White:** Used for clean surfaces and card content.

The application also uses:

- Rounded cards and buttons.
- Reusable UI components.
- Shared typography.
- Consistent spacing and layouts.
- Custom illustrations for the Budgeting Guide.
- Consistent navigation and screen layouts.

The theme is implemented using Compose Material 3 and shared across the Kotlin Multiplatform application.

---

# Technologies Used

- **Kotlin:** Main programming language.
- **Kotlin Multiplatform:** Shared application development.
- **Compose Multiplatform:** Cross-platform user interface development.
- **Material 3:** UI components, colors, typography, and shapes.
- **Kotlin Coroutines:** Asynchronous operations.
- **ViewModel:** UI state management and application logic.
- **Supabase:** Application data storage and data access.
- **Git and GitHub:** Version control and team collaboration.
- **KtLint:** Code formatting and style validation.

---

# Project Structure

The application follows a modular structure that separates UI components, business logic, data models, and repositories.

Main application packages include:

- **Navigation:** Handles navigation between application screens.
- **UI:** Contains the individual application screens.
- **Composables:** Contains reusable UI components, including GuideCard.
- **ViewModels:** Manages screen state and application logic.
- **Models:** Defines application data models.
- **Repositories:** Handles access to application data.
- **Calculation:** Contains financial calculations and purchase-checking logic.
- **Theme:** Defines shared application colors, typography, and shapes.
- **Compose Resources:** Stores shared illustrations and drawable resources.

The Smart Financial Intelligence feature also uses specialized analysis and decision-making components to evaluate financial information and generate recommendations.

---

# Team Collaboration

The project is developed collaboratively using Git and GitHub.

Team members work on separate branches to implement features and integrate their work through pull requests and code reviews.

Code formatting and quality checks are performed using KtLint before submitting pull requests.

The team uses GitHub to manage branches, review code changes, resolve merge conflicts, and coordinate project development.

---

# Future Improvements

Potential future improvements include:

- Additional financial insights and spending analysis.
- More advanced financial forecasting.
- Expanded financial recommendations and alerts.
- Additional budgeting and savings tools.
- Enhanced visual reports and financial summaries.
- Further improvements to the user experience and application accessibility.

---

# Project Conclusion

MyFunds provides students with a centralized platform to organize their finances, manage their budgets, evaluate purchases, and develop healthier financial habits.

By combining financial planning, purchase checking, budgeting education, savings challenges, and intelligent financial analysis, the application aims to make money management easier and more accessible for students.

The project brings together Kotlin Multiplatform development, financial calculations, structured business logic, and a consistent user interface to deliver a practical budgeting solution.
