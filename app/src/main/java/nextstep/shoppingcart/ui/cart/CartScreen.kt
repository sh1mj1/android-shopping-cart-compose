package nextstep.shoppingcart.ui.cart

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import nextstep.shoppingcart.component.BackNavigationTopBar
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.model.CartItem
import nextstep.shoppingcart.model.fakeProductItem
import nextstep.shoppingcart.ui.KoreaPriceFormatter
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    cartScreenHandler: CartScreenHandler,
) {
    Scaffold(
        topBar = {
            BackNavigationTopBar(
                onBackClick = cartScreenHandler::onBackClicked,
                label = "장바구니"
            )
        },
        bottomBar = {
            if (cartItems.isNotEmpty()) {
                BottomAppBar(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable { cartScreenHandler.onOrder(cartItems) }
                ) {
                    Text(
                        modifier = Modifier
                            .fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        text = "주문하기(${KoreaPriceFormatter().format(cartItems.sumOf { it.totalPrice })})",
                    )
                }
            }
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
        ) {
            items(
                items = cartItems,
                key = { cartItem -> cartItem.product.id },
            ) { cartItem ->
                CartItemComponent(
                    cartItem = cartItem,
                    cartItemHandler = cartScreenHandler,
                )
            }
        }
    }
}

@Preview
@Composable
private fun CartScreenPreview() {
    ShoppingCartTheme {
        var cartItems: List<CartItem> by remember {
            mutableStateOf(
                listOf(
                    CartItem(fakeProductItem(1), Quantity(1)),
                    CartItem(fakeProductItem(2), Quantity(2)),
                    CartItem(fakeProductItem(3), Quantity(3)),
                )
            )
        }

        val cartScreenHandler = object : CartScreenHandler {
            override fun onIncrease(cartItem: CartItem) {
                cartItems = cartItems.map {
                    if (it.product.id == cartItem.product.id) {
                        it.copy(quantity = it.quantity + 1)
                    } else {
                        it
                    }
                }
            }

            override fun onDecrease(cartItem: CartItem) {
                cartItems = cartItems.map {
                    if (it.product.id == cartItem.product.id) {
                        it.copy(quantity = it.quantity - 1)
                    } else {
                        it
                    }
                }
            }

            override fun onRemove(cartItem: CartItem) {
                cartItems = cartItems.filter { it.product.id != cartItem.product.id }
            }

            override fun onMaxQuantityExceed(cartItem: CartItem) {
                cartItems = cartItems.map {
                    if (it.product.id == cartItem.product.id) {
                        it.copy(product = it.product.copy(title = "Max Quantity Exceed"))
                    } else {
                        it
                    }
                }
            }

            override fun onMinQuantityExceed(cartItem: CartItem) {
                cartItems = cartItems.map {
                    if (it.product.id == cartItem.product.id) {
                        it.copy(product = it.product.copy(title = "Min Quantity Exceed"))
                    } else {
                        it
                    }
                }
            }

            override fun onBackClicked() {}

            override fun onOrder(cartItems: List<CartItem>) {
                // TODO: not implemented yet
            }

        }

        CartScreen(
            cartItems = cartItems,
            cartScreenHandler = cartScreenHandler,
        )
    }
}

