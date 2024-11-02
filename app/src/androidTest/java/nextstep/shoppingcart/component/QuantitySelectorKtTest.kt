package nextstep.shoppingcart.component

import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class QuantitySelectorKtTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun clickPlus() {
        // given
        composeTestRule.setContent {
            QuantitySelector(
                initialQuantity = Quantity(5),
                quantityChange = QuantityChange.CartItemQuantityChange(),
            )
        }
        composeTestRule.onNode(hasText("5")).assertExists()

        // when
        val button =
            SemanticsMatcher.expectValue(
                SemanticsProperties.Role,
                Role.Button,
            )
        composeTestRule
            .onNode(button.and(hasContentDescription("decrease quantity")))
            .performClick()

        // then
        composeTestRule.onNode(hasText("4")).assertExists()
    }

    @Test
    fun clickMinus() {
// given
        composeTestRule.setContent {
            QuantitySelector(
                initialQuantity = Quantity(1),
                quantityChange = QuantityChange.CartItemQuantityChange(),
            )
        }
        composeTestRule.onNode(hasText("1")).assertExists()

        // when
        val button =
            SemanticsMatcher.expectValue(
                SemanticsProperties.Role,
                Role.Button,
            )
        composeTestRule
            .onNode(button.and(hasContentDescription("increase quantity")))
            .performClick()

        // then
        composeTestRule.onNode(hasText("2")).assertExists()
    }
}
