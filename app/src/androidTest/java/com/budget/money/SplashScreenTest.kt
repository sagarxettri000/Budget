package com.budget.money

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.budget.money.core.model.ThemeMode
import com.budget.money.ui.theme.BudgetTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SplashScreenTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun splashShowsCenteredBrandMarkWithoutLoaderCopy() {
        compose.mainClock.autoAdvance = false
        compose.setContent {
            BudgetTheme(themeMode = ThemeMode.LIGHT) {
                SplashScreen()
            }
        }

        check(compose.onAllNodesWithContentDescription("Budget").fetchSemanticsNodes().isNotEmpty())
        check(compose.onAllNodesWithText("Loading your data…").fetchSemanticsNodes().isEmpty())
        check(compose.onAllNodesWithText("Your money, in balance.").fetchSemanticsNodes().isEmpty())
    }
}
