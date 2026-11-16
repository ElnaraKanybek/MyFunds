# PROJECT NAME: MyFunds

## Team members:

- Elnara Kanybek, Mariya Benlazrek & Youana Beshay

## Goal:

- It is a budgeting app that helps students that struggle financially to save-up. The application includes many screens that allows students to manage and create budgets based on their needs.
- We are planning on adding a dashboard that gives students a quick overview of their financial situation, including their current balance, total income, total expenses, and remaining budget.
- The application will also include progress bars to visually show students how much of their budget they have used and how close they are to reaching their savings goals.
- - The application includes a dashboard that gives students a quick overview of their monthly plan: how much is safe to spend today, the remaining budget, their planned income and their savings goal.
- Students set up their monthly income, payday and savings goal once, divide their flexible spending into budget categories, and track what they spend in each one.
- Students can also add and manage income and expenses, allowing the application to calculate their available balance and show how much money they have left to spend.

## Quick-start

### Prerequisites
- [Android Studio](https://developer.android.com/studio) (latest stable)
- JDK 17 (the JetBrains Runtime bundled with Android Studio works)
- Android SDK (installed through Android Studio)
- Git

### Build and run from source

1. **Clone the repository**
```bash
git clone https://github.com/ElnaraKanybek/MyFunds.git
cd MyFunds
```

2. **Open the project** in Android Studio (**File → Open** → select the root folder) and wait for the Gradle sync to finish.
   If `local.properties` is missing, Android Studio creates it with your SDK path (`sdk.dir=...`).

3. **Run the Android app**
    - In Android Studio: select the `androidApp` run configuration, pick an emulator or a connected device, and click **Run**.

### Check your code style (required before opening a PR)

```bash
./gradlew ktlintFormat   # auto-fix style issues
./gradlew ktlintCheck    # must pass
```

## Features and Application Screens

### 1. Landing Page

![Landing page](../assets/images/landing-page-screen.png)

The landing page provides access to the main application features through navigation buttons:

- Profile
- Budget
- Monthly Setup
- Budgeting Guide
- Can I Afford It?

The application uses a consistent pastel-inspired theme across its screens.

### 2. Profile

![Profile screen](../assets/images/profile-page-screen.png)

Allows users to create and manage their personal profiles.

Profile fields include:

- Full name (required).
- Email address (required).
- Phone number (optional).


### 3. Budget

![Budget screen](../assets/images/budget-screen.png)

Provides an overview of the user's monthly budget.

Features include:

- Monthly budget.
- Amount spent.
- Amount remaining.
- Progress bar to visually represent budget usage.

### 4. Dashboard
![Dashboard screen](../assets/images/dashboard-screen.png)

Provides an overview of the user's financial situation and summarizes important budgeting information in one place.

Features include:
- Available balance.
- Remaining monthly budget.
- Planned income.
- Fixed expenses.
- Flexible spending.
- Safe to spend today.

The dashboard helps users monitor their financial situation and make informed spending decisions.

### 5. Monthly Setup

![Monthly Setup screen](../assets/images/monthly-setup-screen.png)

Allows users to organize their monthly financial information and establish a financial plan.

Features include:

- Monthly income.
- Next payday.
- Financial planning information.

The information entered is used to help users understand their available spending and organize their monthly budget.

### 6. Budgeting Guide

![Budgeting Guide screen](../assets/images/budgeting-guide-screen.png)

Provides educational information to help students develop better financial habits.

The screen contains five educational cards:

- **Tip of the Day:** Provides practical advice about planning purchases and setting weekly spending limits.
- **Budgeting Basics:** Explains income, fixed expenses, variable expenses, and savings.
- **Budgeting Methods:** Introduces the 50/30/20 budgeting rule and zero-based budgeting.
- **Needs vs. Wants:** Explains the difference between essential and non-essential purchases.
- **Avoid Overspending:** Provides strategies to manage impulse purchases, track spending, and control unnecessary expenses.

Each card includes an illustration, a short introduction, and educational information.

### 7. Can I Afford It?

![Can I Afford It screen](../assets/images/can-I-afford-it-screen.png)

Helps users evaluate whether they can afford a purchase based on their financial situation.

Features include:

- Item name input.
- Purchase price input.
- Financial summary.
- Purchase affordability calculation.
- Purchase result to help users understand the impact of a potential purchase.
- AI Advisor integration point.

The Purchase Checker uses the user's financial information to help evaluate purchasing decisions.


### 8. App Navigation  

![App Navigation screen](../assets/images/app-navigation-screen.png)
The application uses a centralized navigation system to allow users to access the different screens.

The main navigation is managed through the AppNavigation composable, which determines which screen is displayed based on the user's selection.

The landing page provides navigation to the following screens:
- Profile
- Monthly Budget
- Budget
- Dashboard
- Can I Afford It?
- Budgeting Guide

Users can return to the landing page through the Back buttons available on the respective screens.

The application also provides a Sign Out option through the landing page and Profile screen.

## Application Theme and Design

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

The theme is implemented using Compose Material 3 and shared across the Kotlin Multiplatform application.

## Technologies Used

- **Kotlin:** Main programming language.
- **Kotlin Multiplatform:** Shared application development.
- **Compose Multiplatform:** Cross-platform user interface development.
- **Material 3:** UI components, colors, typography, and shapes.
- **Kotlin Coroutines:** Asynchronous operations.
- **ViewModel:** UI state management and application logic.
- **Git and GitHub:** Version control and team collaboration.

## Project Structure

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

## Team Collaboration

The project is developed collaboratively using Git and GitHub.

Team members work on separate branches to implement features and integrate their work through pull requests and code reviews.

Code formatting and quality checks are performed using KtLint before submitting pull requests.

## Future Improvements

Potential future improvements include:

- A complete financial dashboard with current balance, total income, total expenses, and remaining budget.
- Visual progress indicators for savings goals.
- Additional financial insights and spending analysis.
- Further AI-powered financial recommendations.
- Additional budgeting and savings tools.
