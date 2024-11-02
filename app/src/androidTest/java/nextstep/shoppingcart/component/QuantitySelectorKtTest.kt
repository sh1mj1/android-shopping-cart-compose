package nextstep.shoppingcart.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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
        var quantity by mutableStateOf(Quantity(1)) // mutableStateOf로 상태 관리
        val quantityChange = {
            CartItemQuantityChange { newQuantity ->
                quantity = newQuantity
            }
        }

        composeTestRule.setContent {
            QuantitySelector(
                quantity = quantity,
                quantityChange = quantityChange(),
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

    @Test
    fun clickMinus() {
        // given
        var quantity by mutableStateOf(Quantity(3)) // mutableStateOf로 상태 관리

        val quantityChange = {
            CartItemQuantityChange { newQuantity ->
                quantity = newQuantity
            }
        }

        composeTestRule.setContent {
            QuantitySelector(
                quantity = quantity,
                quantityChange = quantityChange(),
            )
        }
        composeTestRule.onNode(hasText("3")).assertExists()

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
        composeTestRule.onNode(hasText("2")).assertExists()
    }
}
