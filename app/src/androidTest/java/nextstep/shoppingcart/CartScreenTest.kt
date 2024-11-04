package nextstep.shoppingcart

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.model.CartItem
import nextstep.shoppingcart.model.fakeProductItem
import nextstep.shoppingcart.ui.cart.CartScreen
import nextstep.shoppingcart.ui.cart.CartScreenHandler
import org.junit.Before
import org.junit.Rule
import org.junit.Test

internal class CartScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    private val cartItems: MutableState<List<CartItem>> = mutableStateOf(
        listOf(
            CartItem(fakeProductItem(0), Quantity(1)),
            CartItem(fakeProductItem(1), Quantity(2)),
            CartItem(fakeProductItem(2), Quantity(3)),
        )
    )

    private val navigateBack: MutableState<Boolean> = mutableStateOf(false)

    @Before
    fun setUp() {
        navigateBack.value = false

        composeTestRule.setContent {
            CartScreen(
                cartItems = cartItems.value,
                cartScreenHandler = object : CartScreenHandler {
                    override fun onBackClicked() {
                        navigateBack.value = true
                    }

                    override fun onOrder(cartItems: List<CartItem>) {
                        // TODO("Not yet implemented")
                    }

                    override fun onIncrease(cartItem: CartItem) {
                        cartItems.value = cartItems.value.map {
                            if (it.product.id == cartItem.product.id) {
                                it.copy(quantity = it.quantity + 1)
                            } else {
                                it
                            }
                        }
                    }

                    override fun onDecrease(cartItem: CartItem) {
                        cartItems.value = cartItems.value.map {
                            if (it.product.id == cartItem.product.id) {
                                it.copy(quantity = it.quantity - 1)
                            } else {
                                it
                            }
                        }
                    }

                    override fun onRemove(cartItem: CartItem) {
                        cartItems.value = cartItems.value.filter { it.product.id != cartItem.product.id }
                    }

                    override fun onMaxQuantityExceed(cartItem: CartItem) {
                        cartItems.value = cartItems.value.map {
                            if (it.product.id == cartItem.product.id) {
                                it.copy(product = it.product.copy(title = "Max Quantity Exceed"))
                            } else {
                                it
                            }
                        }
                    }

                    override fun onMinQuantityExceed(cartItem: CartItem) = onRemove(cartItem)
                },
            )
        }
    }

    @Test
    fun 담긴_상품_가격의_총합이_노출된다() {
        // given & when
        cartItems.value = listOf(
            CartItem(fakeProductItem(0), Quantity(1)),
            CartItem(fakeProductItem(1), Quantity(2)),
            CartItem(fakeProductItem(2), Quantity(3)),
        )

        // then
        composeTestRule
            .onNodeWithText("주문하기(14,000원)")
            .assertExists()
            .assertIsDisplayed()
    }

    @Test
    fun CartItem_별_상품_가격의_합이_각각_올바르게_표시된다() {
        // given & when
        cartItems.value = listOf(
            CartItem(fakeProductItem(0), Quantity(1)),
            CartItem(fakeProductItem(1), Quantity(2)),
            CartItem(fakeProductItem(2), Quantity(3)),
        )

        // then
        val expectedTotalPrices = listOf(
            "1,000원", "4,000원", "9,000원"
        )

        expectedTotalPrices.forEachIndexed { index, expectedPrice ->
            composeTestRule
                .onAllNodesWithText(expectedPrice)
                .onFirst()
                .assertExists(expectedPrice)
        }
    }


    @Test
    fun 담긴_상품을_제거할_수_있다() {
        // given
        cartItems.value = listOf(
            CartItem(fakeProductItem(0), Quantity(1)),
            CartItem(fakeProductItem(1), Quantity(2)),
            CartItem(fakeProductItem(2), Quantity(3)),
        )

        // when
        composeTestRule
            .onAllNodesWithContentDescription("Remove Item")
            .onFirst()
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("title0")
            .assertDoesNotExist()

        composeTestRule
            .onNodeWithText("title1")
            .assertExists()
    }

    @Test
    fun 담긴_상품의_수량을_증가시키면_상품_가격에_반영된다() {
        // given
        cartItems.value = listOf(
            CartItem(fakeProductItem(0), Quantity(1)),
            CartItem(fakeProductItem(1), Quantity(2)),
            CartItem(fakeProductItem(2), Quantity(3)),
        )
        composeTestRule
            .onNodeWithText("주문하기(14,000원)")
            .assertExists()
            .assertIsDisplayed()

        // when
        composeTestRule
            .onAllNodesWithContentDescription("increase quantity")
            .onFirst()
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("주문하기(15,000원)")
            .assertExists()
            .assertIsDisplayed()
    }

    @Test
    fun 담긴_상품의_수량을_감소시키면_상품_가격에_반영된다() {
        // given
        cartItems.value = listOf(
            CartItem(fakeProductItem(0), Quantity(2)),
            CartItem(fakeProductItem(1), Quantity(2)),
            CartItem(fakeProductItem(2), Quantity(3)),
        )
        composeTestRule
            .onNodeWithText("주문하기(15,000원)")
            .assertExists()
            .assertIsDisplayed()

        // when
        composeTestRule
            .onAllNodesWithContentDescription("decrease quantity")
            .onFirst()
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("주문하기(14,000원)")
            .assertExists()
            .assertIsDisplayed()
    }

    @Test
    fun 담긴_상품의_수량을_1보다_적게_하면_상품이_삭제된다() {
        // given
        cartItems.value = listOf(
            CartItem(fakeProductItem(0), Quantity(1)),
            CartItem(fakeProductItem(1), Quantity(2)),
            CartItem(fakeProductItem(2), Quantity(3)),
        )

        // when
        composeTestRule
            .onAllNodesWithContentDescription("decrease quantity")
            .onFirst()
            .performClick()

        // then
        composeTestRule
            .onNodeWithText("title0")
            .assertDoesNotExist()
    }
}
