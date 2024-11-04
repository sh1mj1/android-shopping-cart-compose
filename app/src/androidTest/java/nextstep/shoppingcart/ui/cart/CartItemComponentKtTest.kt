package nextstep.shoppingcart.ui.cart

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.model.CartItem
import nextstep.shoppingcart.model.fakeProductItem
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class CartItemComponentKtTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    private val cartItemState: MutableState<CartItem> = mutableStateOf(
        CartItem(fakeProductItem(10), Quantity(1))
    )
    private val isButton = SemanticsMatcher.expectValue(
        SemanticsProperties.Role, Role.Button
    )

    @Before
    fun setUp() {
        composeTestRule.setContent {
            CartItemComponent(
                cartItem = cartItemState.value,
                cartItemHandler = object : CartItemHandler {
                    override fun onIncrease(cartItem: CartItem) {
                        cartItemState.value = cartItemState.value.copy(quantity = cartItem.quantity + 1)
                    }

                    override fun onDecrease(cartItem: CartItem) {
                        cartItemState.value = cartItemState.value.copy(quantity = cartItem.quantity - 1)
                    }

                    override fun onRemove(cartItem: CartItem) {
                        cartItemState.value = cartItemState.value.copy(
                            product = cartItem.product.copy(
                                title = "removed",
                            )
                        )
                    }

                    override fun onMaxQuantityExceed(cartItem: CartItem) {
                        cartItemState.value = cartItemState.value.copy(
                            product = cartItem.product.copy(
                                title = "exceed max quantity.",
                            )
                        )
                    }

                    override fun onMinQuantityExceed(cartItem: CartItem) {
                        cartItemState.value = cartItemState.value.copy(
                            product = cartItem.product.copy(
                                title = "exceed min quantity.",
                            )
                        )
                    }
                }
            )

        }
    }

    @Test
    fun 담긴_상품_가격의_총합이_노출된다() {
        // given & when
        cartItemState.value = cartItemState.value.copy(
            quantity = Quantity(3)
        )

        // then
        composeTestRule
            .onNodeWithText("33,000원")
            .assertExists()
    }

    @Test
    fun 담긴_상품을_제거할_수_있다() {
        // given
        cartItemState.value = cartItemState.value.copy(
            quantity = Quantity(1)
        )

        // when
        composeTestRule
            .onNode(isButton.and(hasContentDescription("Remove Item")))
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("removed")
            .assertExists()
    }

    @Test
    fun 담긴_상품의_수량을_증가시키면_상품_가격에_반영된다() {
        // given
        cartItemState.value = cartItemState.value.copy(
            quantity = Quantity(1)
        )

        // when
        composeTestRule.onNodeWithText("11,000원").assertExists()
        composeTestRule
            .onNode(isButton.and(hasContentDescription("increase quantity")))
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("22,000원")
            .assertExists()
    }

    @Test
    fun 담긴_상품의_수량을_감소시키면_상품_가격에_반영된다() {
        // given
        cartItemState.value = cartItemState.value.copy(
            quantity = Quantity(3)
        )

        // when
        composeTestRule
            .onNode(isButton.and(hasContentDescription("decrease quantity")))
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("22,000원")
            .assertExists()
    }

    @Test
    fun 담긴_상품의_수량을_감소시키면_상품_가격에_반영된다_실패_테스트() {
        // given
        cartItemState.value = cartItemState.value.copy(
            quantity = Quantity(3)
        )

        // when
        composeTestRule
            .onNode(isButton.and(hasContentDescription("decrease quantity")))
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("33,000원")
            .assertDoesNotExist()
    }

    @Test
    fun 담긴_상품의_수량을_1보다_적게_하면_상품이_삭제된다() {
        // given
        cartItemState.value = cartItemState.value.copy(
            quantity = Quantity(3)
        )

        // when
        composeTestRule
            .onNode(isButton.and(hasContentDescription("Remove Item")))
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("removed")
            .assertExists()
    }

}
