# MyFunds – Team AI Usage Documentation

## 1. Project Information

**Project:** MyFunds  
**Course:** Application Development II  
**Team:** Youana Beshay, Mariya Benlazrek & Elnara Kanybek
**AI Tools Used:** ChatGPT, Claude

### Team Members and Responsibilities

| Team Member    | Assigned Feature / Responsibility                                                                                      |
|----------------|------------------------------------------------------------------------------------------------------------------------|
| Youana Beshay  | Can I Afford It screen, Budgeting Guide screen & AI Purchase Advisor screen (AI LevelUp)                               |
| Mariya Benlazrek | Dashboard screen, About Us screen, Budgeting screen improvement &  AI budget coach in dashboard screen (AI LevelUp)    |
| Elnara Kanybek | Database (backend) setup Monthly Setup screen,  All Profile Related Screens & No Spending Challenge sreen (AI LevelUp) |

---

# 2. AI Decision Log (ADR)

This section records significant decisions influenced by AI throughout the team's development process.

Each team member should contribute entries when AI meaningfully influences a project decision.

## ADR-01: Reuse of existing financial logic for purchase checking 

**Date:** November 11, 2026

**Team Member(s) Involved:** Youana

**Decision:**  
What did the team decide?
Reuse the existing MonthlyPlan, PlanRepository, and PlanCalculator to implement the Can I Afford It? purchase-checking functionality. Create a separate PurchaseChecker class to validate purchases and determine affordability without modifying the existing financial calculations.

**Context:**  
What were we trying to accomplish? What problem or situation led to this decision?
The Can I Afford It? screen must compare a potential purchase price with the user's available spending. The application already has financial models, a repository and a PlanCalculator that calculates the user's financial summary. I needed to implement the new feature without replacing existing functionality or duplicating financial formulas.

**Options Considered:**
- Option 1: Create a separate set of financial models and calculations specifically for the Purchase Checker.

- Option 2: Modify the existing PlanCalculator and repository to accommodate the new feature.

- Option 3: Reuse the existing financial summary and create a separate PurchaseChecker class for purchase validation and affordability decisions.

**AI Contribution:**  
What did AI suggest, generate, compare or help the team understand?
AI explained how the existing PlanCalculator and PlanSummary could be reused. It suggested using summary.remainingBudget as the available spending amount and separating purchase validation from financial calculations through a dedicated PurchaseChecker class. AI also explained how to represent different purchase outcomes using a sealed class called PurchaseCheckResult.
**Rationale (Human Decision):**  
Why did the team choose this approach? Explain the team's reasoning.
I chose Option 3 because I wanted to preserve the existing implementation and avoid duplicating financial calculations. Reusing PlanCalculator ensures that the Purchase Checker follows the same financial rules as the other screens. A separate PurchaseChecker also makes the new functionality easier to understand and maintain.

**Lessons Learned:**  
What did the team learn?
I learned that existing business logic can be reused by multiple screens without duplicating calculations. I also learned how separating responsibilities between models, calculation classes, ViewModels and Composable screens improves code organization.

**Consequences / Trade-offs:**  
What are the advantages and disadvantages of the selected approach?
Reusing the existing financial calculations reduces duplicated code and keeps the application consistent. However, because the current implementation only tracks the monthly budget and does not include individual recorded purchases, the available spending calculation is an estimate and may not reflect purchases already made during the month.

---

# AI USAGE: Elnara Kanybek

**Tool:** Claude

### Up to 100% AI (backend)
- Supabase database design and SQL: tables, constraints, triggers, migration
- Authorization: Row Level Security policies, access grants, `AuthGate` (blocks signed-out users)
- Authentication: `AuthRepository`, `AuthViewModel`, `AuthValidator` (registration and login rules)
- Backend data access: `SupabasePlanRepository`, `ProfileRepository`, `SupabaseProvider`

### Up to 50% AI (general app work)
- Screen layouts and styling: Monthly Setup, Profile, Login/Registration screens
- Calculation layer: `PlanCalculator`, `PlanFormParser`
- Navigation changes and the Profile ViewModel

## 2. AI Decision Log (ADR format)

### ADR-001: Use Supabase as the online database
- **Status:** Accepted. Date: Nov 2026.
- **Decision:** Use Supabase (hosted PostgreSQL plus authentication) with the supabase-kt client.
- **Consequences:** No backend to build or host. Needs an internet connection and one shared project, and the free plan pauses after about a week of inactivity.
- **AI role:** AI compared the different database options. The team made the decision.

### ADR-002: Authorization with Row Level Security, and secrets kept out of the repository
- **Status:** Accepted. Date: Nov 2026.
- **Context:** The proposal requires that users only access their own data and that passwords are never stored in plain text.
- **Decision:** Enable Row Level Security on every table with policies based on the signed-in user. Grant table access only to signed-in users. Use only the publishable key in the app, kept in a gitignored `Secrets.kt`. Supabase Auth handles password hashing.
- **Consequences:** Queries with no signed-in user return nothing. Each teammate creates their own `Secrets.kt`.
- **AI role:** AI generated the SQL and security rules. I reviewed them and checked the tables in the Supabase dashboard.

### ADR-003: Authentication gate with one general login error
- **Status:** Accepted. Date: Nov 2026.
- **Context:** Signed-out users must not see screens, and a wrong login must not reveal which field was wrong.
- **Decision:** An `AuthGate` shows only the login and registration screens until a session exists. Failed sign-in shows "Incorrect email or password."
- **Consequences:** Safer, with less detail for users. Network errors get their own message.
- **AI role:** AI generated the authentication code.

### ADR-004: One calculation layer and a repository interface
- **Status:** Accepted. Date: Nov 2026.
- **Context:** The biggest project risk is screens calculating amounts differently or counting them twice.
- **Decision:** Put all formulas in `PlanCalculator`. Screens depend on a `PlanRepository` interface, first with an in-memory version and then a Supabase version.
- **Consequences:** Dashboard, Budget and Can I Afford It must call `PlanCalculator.summarize()`.
- **AI role:** AI generated the code. I reviewed and ran them.

### ADR-005: Profile reads the signed-in account's data
- **Status:** Accepted. Date: Nov 2026.
- **Context:** The Profile screen was already completed in the previous assignments.
- **Decision:** Load name and phone from the `profiles` table and email from the account, with editing and validation.
- **Consequences:** The profile is consistent across sessions.
- **AI role:** AI generated the repository and validation (backend, 100% allowance) and the screen layout (50%)
- 
# AI USAGE LOG - Mariya

### ADR-001: Dashboard reuses PlanCalculator
- **Status:** Accepted. Date: Nov 2026.
- **Context:** I had no Dashboard yet and needed to decide where the calculations should live.
- **Decision:** The Dashboard gets every amount from PlanCalculator.summarize() and never calculates amounts itself. This follows ADR-004 of Elnara.
- **Consequences:** Numbers match on every screen. When PlanSummary lost the available-balance and fixed-expenses fields, my screen stopped compiling and I had to update it.
- **AI role:** Claude’s first suggestion used its own formulas. After I shared our PlanCalculator, it helped me understand how and where to implement it.
- Claude also showed me how to build the progress ring (two arcs drawn on a Canvas, a light track and a colored arc showing the remaining budget as a share of flexible spending, red when over budget) and wrote the code for it. I chose to show the amount inside the ring so it doesn’t rely on color alone.

### ADR-002: Budget screen restyled and restructured around six fixed categories
- **Status:** Accepted. Date: Nov 2026.
- **Context:** The screen already existed but did not match the theme or the proposal, and it did not save data. The Expenses screens were being removed.
- **Decision:** Keep the existing screen as the starting point, restyle it, and restructure it around six fixed categories (Food, School, Transportation, Entertainment, Shopping, Bills) with a BudgetCalculator, ViewModel and repository.
- **Consequences:** The screen matches the proposal, but I lost some old features (presets, method picker).
- Since this is not the main focus of the sprint i made it to work and i will see if i modify the budget screen and add those lost features back.
- **AI role:** Claude was used as a support tool for design and implementation guidance. I adapted the screen to fit the app’s theme, built the category structure, implemented the calculator, ViewModel, repository, 
- AI helped me with the SQL scripts,and told me how to fix some issues found during testing, including budget values being lost when adding spending and database configuration problems.

# 3. AI Technique Log

## Technique Log Entry 01: 

**Date:** November 10-14, 2026

**Team Member(s):** Youana

**Feature / Work Area:** MyFunds application theme and Can I Afford It screen UI

### Challenge / Context

Describe the development challenge and the requirement being addressed.
The challenge was to create a consistent visual theme for the MyFunds application and develop the user interface for the Can I Afford It screen. The goal was to make the screen visually consistent with the application's design while including the required input fields, budget information, purchase results, warnings, and Ask AI Advisor section.

### AI Tool(s)

- AI tool: ChatGPT
- Purpose:Generate and refine Kotlin Compose UI code for the MyFunds theme and Can I Afford It screen.

### Prompting Approaches Used

- [ ] Zero-shot
- [x] Few-shot
- [x] Structured prompting
- [x] Multi-step prompting
- [x] Reasoning / decomposition
- [ ] Knowledge generation
- [ ] CoT / reasoning
- [x] Prompt chaining
- [ ] Meta-prompting
- [ ] Self-consistency

### Prompt Elements Used

- [x] Goal
- [x] Context
- [x] Requirements
- [x] Constraints
- [x] Examples
- [x] Output format


### Iteration / Adaptation

Describe how the prompts or approach changed. Include significant rejected suggestions, corrections or changes in strategy.
The initial prompts focused on creating the MyFunds visual theme using the selected pastel color palette:

Grape Taffy — #EFD8FE

Limestoned — #A6CE9D

Blue Lips — #AEBEE2

Cuttlefish — #7ABFC2

Beefy Pink — #DEC5EC

The prompts were then used to generate and refine the Can I Afford It screen UI. A visual reference was provided to guide the layout and appearance. The generated code was adapted to follow the existing project structure, theme colors, and Compose components.
### Verification

Explain how the team member verified the AI output:
- Compilation: Compilation of the final UI code has not yet been confirmed.

- Unit tests: No unit tests were performed specifically for the visual theme or screen layout.

- Manual testing: The proposed UI was reviewed against the visual reference and the screen requirements. Runtime testing still needs to be confirmed.

- Code review: The generated code was reviewed and adjusted to fit the existing MyFunds theme and application structure.

- Other verification: Checked that the proposed screen included the required UI elements, such as item and price inputs, budget information, purchase results, warnings, and the Ask AI Advisor section.

### AI Output

- [x] Used essentially as generated
- [x] Modified
- [x] Used as reference / ideas
- [ ] Rejected

### Code Impact

Estimated percentage of the relevant feature's final code generated by AI: 40%

### Time

Estimated total time spent on AI interaction, including iterations and debugging: 1 hour.

### Result / Reflection

Describe the outcome and whether the AI technique was effective.
ChatGPT was effective in accelerating the creation of the MyFunds theme and the Can I Afford It screen UI. 
It helped translate the visual requirements and reference design into Kotlin Compose code.
The generated code was reviewed and adapted to fit the existing project. The experience also demonstrated the importance of checking AI-generated UI code for consistency with the application's existing theme and structure.

---

## Technique Log Entry 02: [Challenge / Feature]

**Date:**
Nov 2026
**Team Member(s):** Mariya

**Feature / Work Area:**
Dashboard Screen and Budget Screen
**Challenge / Context:**
I had no Dashboard, so after structuring it, i asked Claude where the calculations should live, 
and how to build the progress ring. My Budget screen already existed, but it did not match the app’s theme or the proposal (fixed categories, limits, saving data),
so I have Claude to help me restyle and restructure it.
**AI Tool(s):**
Claude
**Prompting Approaches Used:**
- [ ] Zero-shot
- [x] Few-shot
- [x] Structured prompting
- [x] Multi-step prompting
- [x] Reasoning / decomposition
- [ ] Knowledge generation
- [ ] CoT / reasoning
- [ ] Prompt chaining
- [ ] Meta-prompting
- [ ] Self-consistency

**Prompt Elements Used:**
- [x] Goal
- [x] Context
- [x] Requirements
- [x] Constraints
- [x] Examples
- [x] Output format

**Iteration / Adaptation:**
As development progressed, I provided more context such as existing files, screenshots, and error messages to make the solutions fit the project better. 
The dashboard ring went through several revisions before the final design. The Budget screen also involved a lot of back-and-forth, with some design suggestions being adjusted or rejected to better match the app. 
AI was also used to explain the budget calculations,
helping me understand and verify the logic before implementing and refining the final solution.
**Verification:**
Compilation: fixed errors one at a time.
Manual testing: ran the app, entered budgets and spending, and found the bugs above. 
Code review: compared both screens with the mockups and the acceptance criteria in our proposal.
**AI Output:**
- [ ] Used essentially as generated
- [ ] Modified
- [x] Used as reference / ideas
- [ ] Rejected

**Code Impact:** 30%

**Time:** 4 hours.

**Result / Reflection:**
Claude saved time on structure, the ring and the calculator, and it explained compiler and Supabase errors well.
---

# 4. Team AI Conversation and Prompt Register


## Team Member: Youana

### Entry 01 – Theme Generation

**Date:** October 25, 2026

**Feature / Topic:** Theme Generation – Code Generation

**AI Tool:** ChatGPT

**Original Prompt:**

```text
Generate the MyFunds application theme using Kotlin Compose and the selected color palette based on the mockups I provided.
```

**AI-Generated Output:**

```kotlin
// Paste the complete generated MyFunds theme code here.

package com.example.myfunds.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==========================================
// 1. MYFUNDS COLOR PALETTE
// ==========================================

object MyFundsColors {

    // Primary brand colors
    val Teal = Color(0xFF79BFC2)
    val TealDark = Color(0xFF367F86)
    val TealLight = Color(0xFFDDF0F0)

    // Lavender colors
    val Lavender = Color(0xFFDCC5EA)
    val LavenderLight = Color(0xFFF3E4FA)
    val LavenderDark = Color(0xFFAA80C8)

    // Blue colors
    val Periwinkle = Color(0xFFB0BFE3)
    val PeriwinkleLight = Color(0xFFE3EAF8)

    // Background colors
    val Background = Color(0xFFF8F7FA)
    val White = Color(0xFFFFFFFF)
    val SurfaceVariant = Color(0xFFF1EFF5)

    // Text colors
    val TextPrimary = Color(0xFF202B30)
    val TextSecondary = Color(0xFF64717D)
    val TextDisabled = Color(0xFFA5ADB5)

    // Financial status colors
    val Success = Color(0xFF4CA181)
    val SuccessBackground = Color(0xFFE5F2E5)

    val Error = Color(0xFFE66E7C)
    val ErrorBackground = Color(0xFFF9DEDE)

    val Warning = Color(0xFFE7AD65)
    val WarningBackground = Color(0xFFFFF0DA)

    val Info = Color(0xFF789BC9)
    val InfoBackground = Color(0xFFE3ECF9)

    // UI details
    val Border = Color(0xFFE2E5EC)
    val Divider = Color(0xFFF0F0F3)
    val IconBackground = Color(0xFFF0DDF9)
}

// ==========================================
// 2. LIGHT COLOR SCHEME
// ==========================================

private val LightColorScheme = lightColorScheme(

    primary = MyFundsColors.Teal,
    onPrimary = MyFundsColors.TextPrimary,
    primaryContainer = MyFundsColors.TealLight,
    onPrimaryContainer = Color(0xFF24484A),

    secondary = MyFundsColors.Lavender,
    onSecondary = Color(0xFF30243A),
    secondaryContainer = MyFundsColors.LavenderLight,
    onSecondaryContainer = Color(0xFF483354),

    tertiary = MyFundsColors.Periwinkle,
    onTertiary = Color(0xFF27334D),
    tertiaryContainer = MyFundsColors.PeriwinkleLight,
    onTertiaryContainer = Color(0xFF354767),

    background = MyFundsColors.Background,
    onBackground = MyFundsColors.TextPrimary,

    surface = MyFundsColors.White,
    onSurface = MyFundsColors.TextPrimary,

    surfaceVariant = MyFundsColors.SurfaceVariant,
    onSurfaceVariant = MyFundsColors.TextSecondary,

    error = MyFundsColors.Error,
    onError = Color.White,
    errorContainer = MyFundsColors.ErrorBackground,
    onErrorContainer = Color(0xFF8C3030),

    outline = MyFundsColors.Border,
    outlineVariant = MyFundsColors.Divider,

    inversePrimary = MyFundsColors.TealDark
)

// ==========================================
// 3. DARK COLOR SCHEME
// ==========================================

private val DarkColorScheme = darkColorScheme(

    primary = Color(0xFF91D0D1),
    onPrimary = Color(0xFF183638),
    primaryContainer = Color(0xFF315D60),
    onPrimaryContainer = Color(0xFFDDF0F0),

    secondary = Color(0xFFDCC5EA),
    onSecondary = Color(0xFF382A42),
    secondaryContainer = Color(0xFF574365),
    onSecondaryContainer = Color(0xFFF3E4FA),

    tertiary = Color(0xFFB0BFE3),
    onTertiary = Color(0xFF26334C),
    tertiaryContainer = Color(0xFF40516F),
    onTertiaryContainer = Color(0xFFE3EAF8),

    background = Color(0xFF171A20),
    onBackground = Color(0xFFF1F0F5),

    surface = Color(0xFF20242B),
    onSurface = Color(0xFFF1F0F5),

    surfaceVariant = Color(0xFF30333D),
    onSurfaceVariant = Color(0xFFC2C4CF),

    error = Color(0xFFFF9A9F),
    onError = Color(0xFF601B25),
    errorContainer = Color(0xFF702F38),
    onErrorContainer = Color(0xFFFFDADB),

    outline = Color(0xFF606571),
    outlineVariant = Color(0xFF414550),

    inversePrimary = MyFundsColors.TealDark
)

// ==========================================
// 4. TYPOGRAPHY
// ==========================================

private val MyFundsTypography = Typography(

    displayLarge = TextStyle(
        fontSize = 36.sp,
        fontWeight = FontWeight.Bold
    ),

    headlineLarge = TextStyle(
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold
    ),

    headlineMedium = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    ),

    headlineSmall = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    ),

    titleLarge = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
    ),

    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold
    ),

    titleSmall = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold
    ),

    bodyLarge = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),

    bodyMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal
    ),

    bodySmall = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal
    ),

    labelLarge = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold
    ),

    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    ),

    labelSmall = TextStyle(
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium
    )
)

// ==========================================
// 5. SHAPES
// ==========================================

private val MyFundsShapes = Shapes(

    small = RoundedCornerShape(12.dp),

    medium = RoundedCornerShape(20.dp),

    large = RoundedCornerShape(28.dp),

    extraLarge = RoundedCornerShape(32.dp)
)

// ==========================================
// 6. MYFUNDS APPLICATION THEME
// ==========================================

@Composable
fun MyFundsTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MyFundsTypography,
        shapes = MyFundsShapes,
        content = content
    )
}

```

### Entry 02 – Can I Afford It ViewModel

**Date:** November 10–14, 2026

**Feature / Topic:** Loading Function – Code Generation

**AI Tool:** ChatGPT

**Original Prompt:**

```text
I am implementing the Can I Afford It feature in my MyFunds budgeting application using Kotlin Multiplatform and Jetpack Compose.

I already have:
- A PlanRepository interface with a getPlan() function.
- A MonthlyPlan model.
- A PlanCalculator that provides a summarize() function.
- A PlanSummary model containing the user's calculated financial information.
- An existing CanIAffordItViewModel.

Help me implement the loadFinancialInformation() function inside my existing CanIAffordItViewModel.

The function should:
1. Set the loading state to true when loading begins.
2. Retrieve the user's saved monthly plan from PlanRepository.
3. Handle the case where no financial plan is available by setting the summary to null.
4. If a plan exists, use PlanCalculator.summarize() to calculate the financial summary.
5. Use recordedSpending = 0.0 because the current implementation only tracks the monthly budget.
6. Obtain today's date using kotlinx.datetime.
7. Handle exceptions without crashing the application.
8. Set the loading state back to false after the operation, including when an exception occurs.

Use the existing classes and structure. Do not replace or redesign my existing implementation. Explain the function and include meaningful comments.
```

**AI-Generated Output:**

```kotlin
/**
 * Retrieves the user's saved monthly plan and calculates their current financial summary.
 * If no financial plan exists or loading fails, the summary
 * and previous purchase result are cleared.
 */
fun loadFinancialInformation() {
    viewModelScope.launch {

        isLoading = true

        try {

            // Retrieve the user's saved monthly plan
            val plan = repository.getPlan()

            // Check if a plan exists
            if (plan == null) {
                summary = null
                purchaseResult = null
                return@launch
            }

            // Calculate the user's financial summary
            summary = PlanCalculator.summarize(
                plan = plan,
                recordedSpending = 0.0,
                today = Clock.System.todayIn(
                    TimeZone.currentSystemDefault()
                )
            )

        } catch (e: Exception) {

            // Clear the summary if loading fails
            summary = null
            purchaseResult = null

        } finally {

            // Stop loading regardless of the outcome
            isLoading = false
        }
    }
}
```
### Entry 03 – Can I Afford It Screen

**Date:** November 10–14, 2026

**Feature / Topic:** Can I Afford It Screen – UI Code Generation

**AI Tool:** ChatGPT

**Original Prompt:**

```text
Generate the Can I Afford It screen UI using Kotlin Multiplatform and Jetpack Compose. Follow the provided mockup and reuse my existing MyFunds theme, colors, and typography. Include item name and price input fields, budget overview, Check Purchase button, affordability results, warning messages, and an Ask AI Advisor section. Connect the UI to my existing CanIAffordItViewModel without replacing or modifying my existing business logic. Keep the design clean, modern, and consistent with the rest of MyFunds.
```

**AI-Generated Output:**

```kotlin
package com.example.myfunds.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Repositories.PlanRepositoryProvider
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.ViewModels.CanIAffordItViewModel
import com.example.myfunds.theme.MyFundsColors


/**
 * This file has been generated by AI.
 * I simply gave it the files I have created for "CanIAffordIt" screen such as the
 * PurchaseCheckResult, PurchaseChecker & CanIAffordItViewModel. I gave it the mockup from our proposal
 * document and the MonthlySetupScreen.kt.
 */

@Composable
fun CanIAffordItScreen(
    onAskAIAdvisor: (PurchaseCheckResult) -> Unit,
    viewModel: CanIAffordItViewModel = viewModel {
        CanIAffordItViewModel(PlanRepositoryProvider.repository)
    }
) {

    // Load the user's financial information when the screen opens
    LaunchedEffect(Unit) {
        viewModel.loadFinancialInformation()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyFundsColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // =====================================
        // SCREEN HEADER
        // =====================================

        Text(
            text = "Can I Afford It?",
            style = MaterialTheme.typography.headlineMedium,
            color = MyFundsColors.TextPrimary,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "Let's check if it fits your budget.",
            style = MaterialTheme.typography.bodyMedium,
            color = MyFundsColors.TextSecondary
        )

        Spacer(Modifier.height(20.dp))

        // =====================================
        // PURCHASE INFORMATION CARD
        // =====================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MyFundsColors.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                // Item name field
                Text(
                    text = "Item name",
                    style = MaterialTheme.typography.titleSmall,
                    color = MyFundsColors.TextPrimary
                )

                Spacer(Modifier.height(6.dp))

                OutlinedTextField(
                    value = viewModel.itemName,
                    onValueChange = viewModel::onItemNameChange,
                    placeholder = {
                        Text("e.g. New headphones")
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.ShoppingBag,
                            contentDescription = "Item"
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                // Purchase price field
                Text(
                    text = "Purchase price",
                    style = MaterialTheme.typography.titleSmall,
                    color = MyFundsColors.TextPrimary
                )

                Spacer(Modifier.height(6.dp))

                OutlinedTextField(
                    value = viewModel.price,
                    onValueChange = viewModel::onPriceChange,
                    placeholder = {
                        Text("Enter purchase price")
                    },
                    prefix = {
                        Text("$")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // =====================================
        // AVAILABLE SPENDING CARD
        // =====================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MyFundsColors.PeriwinkleLight
            )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.AccountBalanceWallet,
                    contentDescription = "Available spending",
                    modifier = Modifier.size(48.dp),
                    tint = MyFundsColors.TealDark
                )

                Spacer(Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Available Spending",
                        style = MaterialTheme.typography.titleSmall,
                        color = MyFundsColors.TextSecondary
                    )

                    Spacer(Modifier.height(4.dp))

                    if (viewModel.isLoading) {

                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = MyFundsColors.TealDark,
                            strokeWidth = 2.dp
                        )

                    } else if (viewModel.summary != null) {

                        Text(
                            text = formatMoney(
                                viewModel.summary!!.remainingBudget
                            ),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MyFundsColors.TextPrimary,
                            fontWeight = FontWeight.Bold
                        )

                    } else {

                        Text(
                            text = "Not available",
                            style = MaterialTheme.typography.titleMedium,
                            color = MyFundsColors.TextSecondary
                        )
                    }

                    Text(
                        text = "Based on your saved monthly budget.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MyFundsColors.TextSecondary
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // =====================================
        // CHECK PURCHASE BUTTON
        // =====================================

        Button(
            onClick = viewModel::checkPurchase,
            enabled = !viewModel.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MyFundsColors.LavenderDark,
                contentColor = MyFundsColors.White
            )
        ) {

            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null
            )

            Spacer(Modifier.width(10.dp))

            Text(
                text = "Check Purchase",
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(20.dp))

        // =====================================
        // PURCHASE RESULT
        // =====================================

        when (val result = viewModel.purchaseResult) {

            // AFFORDABLE RESULT
            is PurchaseCheckResult.AffordableItem -> {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MyFundsColors.SuccessBackground
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Affordable",
                                tint = MyFundsColors.Success,
                                modifier = Modifier.size(38.dp)
                            )

                            Spacer(Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = "You can afford this!",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MyFundsColors.TextPrimary
                                )

                                Text(
                                    text = "This purchase fits within your available spending.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MyFundsColors.TextSecondary
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // Purchase financial details
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MyFundsColors.White
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {

                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {

                                ResultLine(
                                    "Item price",
                                    formatMoney(result.priceOfItem)
                                )

                                ResultLine(
                                    "Available spending",
                                    formatMoney(result.availableSpending)
                                )

                                ResultLine(
                                    "Projected remaining",
                                    formatMoney(result.remainingBudget),
                                    valueColor = MyFundsColors.Success
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        // Ask AI Advisor
                        AIAdvisorButton(
                            backgroundColor = MyFundsColors.TealLight,
                            onClick = {
                                onAskAIAdvisor(result)
                            }
                        )
                    }
                }
            }

            // UNAFFORDABLE RESULT
            is PurchaseCheckResult.UnaffordableItem -> {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MyFundsColors.ErrorBackground
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.Error,
                                contentDescription = "Not affordable",
                                tint = MyFundsColors.Error,
                                modifier = Modifier.size(38.dp)
                            )

                            Spacer(Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = "You can't afford this right now.",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MyFundsColors.TextPrimary
                                )

                                Text(
                                    text = "This purchase would exceed your available spending by ${
                                        formatMoney(result.overBudget)
                                    }.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MyFundsColors.TextSecondary
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // Purchase financial details
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MyFundsColors.White
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {

                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {

                                ResultLine(
                                    "Item price",
                                    formatMoney(result.priceOfItem)
                                )

                                ResultLine(
                                    "Available spending",
                                    formatMoney(result.availableSpending)
                                )

                                ResultLine(
                                    "Amount over budget",
                                    formatMoney(result.overBudget),
                                    valueColor = MyFundsColors.Error
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        // Ask AI Advisor
                        AIAdvisorButton(
                            backgroundColor = MyFundsColors.LavenderLight,
                            onClick = {
                                onAskAIAdvisor(result)
                            }
                        )
                    }
                }
            }

            // INVALID INPUT
            is PurchaseCheckResult.InvalidInput -> {

                MessageCard(
                    message = result.message,
                    backgroundColor = MyFundsColors.ErrorBackground
                )
            }

            // MISSING FINANCIAL INFORMATION
            PurchaseCheckResult.MissingFinancialInformation -> {

                MessageCard(
                    message = "Please complete Monthly Setup before checking a purchase.",
                    backgroundColor = MyFundsColors.WarningBackground
                )
            }

            // NO PURCHASE HAS BEEN CHECKED YET
            null -> Unit
        }

        Spacer(Modifier.height(24.dp))

        // =====================================
        // FINANCIAL DISCLAIMER
        // =====================================

        Text(
            text = "This result is an estimate based on your saved monthly financial plan. It does not guarantee your actual bank balance.",
            style = MaterialTheme.typography.bodySmall,
            color = MyFundsColors.TextSecondary
        )
    }
}

// =====================================
// PURCHASE RESULT LINE
// =====================================

@Composable
private fun ResultLine(
    label: String,
    value: String,
    valueColor: Color = MyFundsColors.TextPrimary
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MyFundsColors.TextSecondary,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}

// =====================================
// AI ADVISOR BUTTON
// =====================================

@Composable
private fun AIAdvisorButton(
    backgroundColor: Color,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = MyFundsColors.TextPrimary
        )
    ) {

        Icon(
            imageVector = Icons.Default.Lightbulb,
            contentDescription = "AI Advisor"
        )

        Spacer(Modifier.width(8.dp))

        Text(
            text = "Ask AI Advisor",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.weight(1f))

        Text("›")
    }
}

// =====================================
// INFORMATION / ERROR MESSAGE CARD
// =====================================

@Composable
private fun MessageCard(
    message: String,
    backgroundColor: Color
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        )
    ) {

        Text(
            text = message,
            modifier = Modifier.padding(16.dp),
            color = MyFundsColors.TextPrimary,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

```
### Entry 04 – Dashboard Progress Ring

**Date:** November 2026

**Feature / Topic:** Code Generation

**AI Tool:** Claude

**Original Prompt:**
```text
Generate a Jetpack Compose budget progress ring that matches my existing Material 3 theme.
The ring should show a background track, a colored progress arc representing the remaining budget
```

**AI-Generated Output:**
```kotlin
// A ring drawn with two arcs: a light track and a colored arc on top
@Composable
fun ProgressRing(progress: Float, color: Color, centerText: String, smallText: String) {
    val trackColor = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onTertiary

    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(104.dp)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 12.dp.toPx()
            val inset = strokeWidth / 2
            val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)

            // Background track (full circle)
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            // Colored arc (the part that is left)
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
    }
}
```

## Entry 05 - Icons Images

**Date:** October 30 2026

**Feature / Topic:** Image Generation

**AI Tool:** ChatGPT

**Original Prompt:**
```text
Generate individual icon images for the budgeting guide using the pictures I provided you with. Try to make the output exactly like the images provided.   
```

**AI-Generated Output:**
- <b>All the icon images in C:\MyFunds-Project-V2\MyFunds\shared\src\commonMain\composeResources\drawable are generated by AI.</b>
## Team Member: Elnara

### Entry 01 – Calculation Layer (first version)

**Date:** November 2026

**Feature / Topic:** Data Models and Calculation Layer – Code Generation

**AI Tool:** Claude

**Original Prompt :**

```text
Create the data models and the calculation layer
```

**AI-Generated Output:**

```kotlin
fun summarize(plan: MonthlyPlan, recordedSpending: Double, today: LocalDate): PlanSummary {
    val fixed = fixedExpensesTotal(plan)
    val available = plan.income - fixed
    val flexible = available - plan.savingsGoal
    val remaining = flexible - recordedSpending
    val days = daysUntilPayday(today, plan.payday)
    val safe = (remaining / days).coerceAtLeast(0.0)

    return PlanSummary(
        plannedIncome = plan.income,
        fixedExpensesTotal = fixed,
        availableBalance = available,
        flexibleSpending = flexible,
        recordedSpending = recordedSpending,
        remainingBudget = remaining,
        daysUntilPayday = days,
        safeToSpendToday = safe,
        isOverBudget = remaining < -EPSILON,
        isOverCommitted = flexible < -EPSILON,
    )
}

@Test
fun formulasAreCorrect() {
    val s = PlanCalculator.summarize(plan(), recordedSpending = 150.0, today = today)
    assertMoney(850.0, s.fixedExpensesTotal)
    assertMoney(1150.0, s.availableBalance)
    assertMoney(950.0, s.flexibleSpending)
    assertMoney(800.0, s.remainingBudget)
    assertEquals(10, s.daysUntilPayday)
    assertMoney(80.0, s.safeToSpendToday)
    assertFalse(s.isOverBudget)
    assertFalse(s.isOverCommitted)
}
```

### Entry 02 – Monthly Setup Form Parsing

**Date:** November 2026

**Feature / Topic:** Monthly Setup Screen – Code Generation

**AI Tool:** Claude

**Original Prompt:**

```text
Implement the Monthly Setup screen for MyFunds, including input validation and the repository needed to store the plan.
```

**AI-Generated Output:**

```kotlin
/** Accepts "12.5" and "12,5". Rejects blanks, NaN and Infinity. */
fun parseAmount(text: String): Double? =
    text.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }
```

### Entry 03 – Monthly Setup Redesign from the Mockups (first version)

**Date:** November 2026

**Feature / Topic:** Monthly Setup Screen – UI Code Generation

**AI Tool:** Claude

**Original Prompt:**

```text
We are removing the Expenses screen and all of the logic associated with it, and using the Budget categories instead. Update the Supabase tables and the code accordingly. 
```

*(Attached: six Figma mockup screenshots: login, sign up, monthly setup (two screens), profile, edit profile.)*

**AI-Generated Output:**

```kotlin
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

private fun paydayLabel(iso: String): String {
    val parts = iso.trim().split("-")
    if (parts.size != 3) return "Select date"
    val month = parts[1].toIntOrNull()?.let { MONTHS.getOrNull(it - 1) } ?: return "Select date"
    val day = parts[2].toIntOrNull() ?: return "Select date"
    return "$month $day"
}
```

### Entry 04 – Registration Screen Password Rule

**Date:** November 2026

**Feature / Topic:** Login and Registration Screens – UI Code Generation

**AI Tool:** Claude

**Original Prompt :**

```text
(Same prompt as Entry 03: redesign the Registration screens so that they match the attached login and sign up mockups.)
```

**AI-Generated Output:**

```kotlin
val longEnough = password.length >= AuthValidator.MIN_PASSWORD_LENGTH

Row(verticalAlignment = Alignment.CenterVertically) {
    Icon(
        Icons.Default.CheckCircle,
        contentDescription = null,
        tint = if (longEnough) MyFundsColors.Success else MyFundsColors.TextDisabled,
        modifier = Modifier.size(24.dp),
    )
    Spacer(Modifier.width(10.dp))
    Text(
        "At least ${AuthValidator.MIN_PASSWORD_LENGTH} characters",
        fontWeight = FontWeight.SemiBold,
        color = if (longEnough) MyFundsColors.Success else MyFundsColors.TextSecondary,
    )
}
```
