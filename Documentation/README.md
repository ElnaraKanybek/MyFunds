# Milestone 1b: README.md Template

## PROJECT NAME: MyFunds

## Team members:

- Elnara Kanybek, Mariya Benlazrek & Youana Beshay

## Goal:

- It is a budgeting app that helps students that struggle financially to save-up. 
- The application includes many screens that allows students to manage and create budgets based on their needs.
- We are planning on adding a dashboard that gives students a quick overview of their financial situation, including their current balance, total income, total expenses, and remaining budget.
  The application will also include progress bars to visually show students how much of their budget they have used and how close they are to reaching their savings goals.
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

## Screenshots of application

### Landing page

![Landing page](../assets/images/landingpage_screen.png)

3 buttons that allow you to navigate to the desired screen:

- Profile
- Expenses
- Budget

### Profile

![Profile screen](../assets/images/profile_screen.png)

Allows you to create and save a profile with fields:

- full name (required)
- email (required)
- phone (optional)
- about me (to understand and have more info on the person's spending or goals)
  saved profiles are shown in a list underneath to confirm successful creation

### Expenses

![Expenses screen](../assets/images/expenses_screen.png)

- Recent expenses
- Amount, category and date for each expense
- Total expenses

**Add expense** form fields: amount, category, date, description.

### Budget

![Budget screen](../assets/images/budget_screen.png)

- Monthly budget
- Amount spent
- Amount remaining
- Progress bar
