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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class QuantitySelectorKtTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    private var quantity by mutableStateOf(Quantity(1))
    private var maxQuantityExceed by mutableStateOf(false)
    private var minQuantityExceed by mutableStateOf(false)

    val quantityChangeHandle = {
        CartItemQuantityHandle(
            object : OnQuantityChangeHandler {
                override fun onUpdated(updatedQuantity: Quantity) {
                    quantity = updatedQuantity
                }

                override fun onMaxExceed() {
                    maxQuantityExceed = true
                }

                override fun onMinExceed() {
                    minQuantityExceed = true
                }

                override fun onRemove() {
                    TODO("Not yet implemented")
                }
            }
        )
    }

    @Before
    fun setUp() {
        maxQuantityExceed = false
        minQuantityExceed = false

        composeTestRule.setContent {
            QuantitySelector(
                quantity = quantity,
                quantityHandle = quantityChangeHandle(),
            )
        }
    }

    @Test
    fun 수량이_한_개_일때_증가() {
        // given
        quantity = Quantity(1)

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
    fun 수량이_세_개_일때_감소() {
        // given
        quantity = Quantity(3)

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

    @Test
    fun 수량이_1_일때_감소시키면_최소_범위_초과_에러() {
        // given
        quantity = Quantity(1)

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
        assertTrue(minQuantityExceed)
    }

    @Test
    fun 수량이_9_일때_증가시키면_최대_범위_초과_에러() {
        // given
        quantity = Quantity(9)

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
        assertTrue(maxQuantityExceed)
    }

    // TODO: 이런 식으로 해도 검증이 안됨..
//    @Test
//    fun `수량이_1_일때_감소시키면_최소_초과_에러`() {
//        // given
//        quantity = Quantity(1)
//
//        // when
//        val button =
//            SemanticsMatcher.expectValue(
//                SemanticsProperties.Role,
//                Role.Button,
//            )
//
//        // then: 예외가 발생해야 함
//        assertThrows(IllegalStateException::class.java) {
//            composeTestRule
//                .onNode(button.and(hasContentDescription("decrease quantity")))
//                .performClick()
//        }
//    }
}
