package nextstep.shoppingcart.presentation.cart

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import nextstep.shoppingcart.component.BackNavigationTopBar
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.model.CartProduct
import nextstep.shoppingcart.model.fakeProductItem
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onBackClicked: () -> Unit,
    cartProducts: List<CartProduct>,
    onQuantityChange: (CartProduct) -> Unit,
    onMaxQuantityExceed: (CartProduct) -> Unit,
    onMinQuantityExceed: (CartProduct) -> Unit,
    onRemove: (CartProduct) -> Unit,
) {
    Scaffold(
        topBar = {
            BackNavigationTopBar(onBackClick = onBackClicked, label = "장바구니")
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding)
        ) {
            items(
                key = { cartProduct -> cartProduct.product.id },
                items = cartProducts,
            ) { cartProduct ->
                CartItem(
                    cartProduct = cartProduct,
                    onQuantityChange = {
                        onQuantityChange(
                            cartProduct.copy(quantity = it)
                        )
                    },
                    onMaxQuantityExceed = { onMaxQuantityExceed(cartProduct) },
                    onMinQuantityExceed = { onMinQuantityExceed(cartProduct) },
                    onRemove = {
                        onRemove(cartProduct)
                    }
                )
            }
        }
    }
}

@Preview
@Composable
private fun CartScreenPreview() {
    ShoppingCartTheme {
        var cartProducts by remember {
            mutableStateOf(
                listOf(
                    CartProduct(fakeProductItem(1), Quantity(1)),
                    CartProduct(fakeProductItem(3), Quantity(1)),
                    CartProduct(fakeProductItem(5), Quantity(1)),
                )
            )
        }

        val onQuantityChange = { changedCartProduct: CartProduct ->
            cartProducts = cartProducts.map {
                if (it.product.id == changedCartProduct.product.id) {
                    changedCartProduct
                } else {
                    it
                }
            }
        }

        val onRemove = { cartProduct: CartProduct ->
            cartProducts = cartProducts.filter { cartProduct.product.id != it.product.id }
        }

        val onMaxQuantityExceed = { cartProduct: CartProduct ->
            cartProducts = cartProducts.map {
                if (it.product.id == cartProduct.product.id) {
                    it.copy(product = it.product.copy(title = "Max Quantity Exceed"))
                } else {
                    it
                }
            }
        }

        val onMinQuantityExceed = { cartProduct: CartProduct ->
            onRemove(cartProduct)
        }

        CartScreen(
            cartProducts = cartProducts,
            onBackClicked = { },
            onQuantityChange = { onQuantityChange(it) },
            onMaxQuantityExceed = { onMaxQuantityExceed(it) },
            onMinQuantityExceed = { onMinQuantityExceed(it) },
            onRemove = { onRemove(it) },
        )
    }
}
