package nextstep.shoppingcart.ui.cart

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import nextstep.shoppingcart.component.BackNavigationTopBar
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.component.QuantityHandle
import nextstep.shoppingcart.component.QuantitySelector
import nextstep.shoppingcart.model.CartItem
import nextstep.shoppingcart.model.fakeProductItem
import nextstep.shoppingcart.ui.KoreaPriceFormatter
import nextstep.shoppingcart.ui.product.ProductItemImage
import nextstep.shoppingcart.ui.product.ProductItemPrice
import nextstep.shoppingcart.ui.product.ProductItemTitle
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
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
        ) {
            items(
                items = cartItems,
                key = { cartItem -> cartItem.product.id },
            ) { cartItem ->
                ConstraintLayout(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                        .border(
                            border = BorderStroke(width = 1.dp, color = Color.LightGray),
                        ),
                ) {
                    val (
                        productName,
                        productImage,
                        closeButton,
                        price,
                        quantitySelector,
                    ) = createRefs()

                    ProductItemTitle(
                        itemTitle = cartItem.product.title,
                        fontSize = 20.sp,
                        modifier = Modifier.constrainAs(productName) {
                            top.linkTo(parent.top, margin = 18.dp)
                            start.linkTo(parent.start, margin = 18.dp)
                            bottom.linkTo(productImage.top)
                        },
                    )

                    ProductItemImage(
                        url = cartItem.product.imageUrl,
                        modifier = Modifier.constrainAs(productImage) {
                            top.linkTo(productName.bottom, margin = 6.dp)
                            start.linkTo(productName.start)
                            bottom.linkTo(quantitySelector.bottom)
                        },
                    )

                    IconButton(
                        onClick = { cartScreenHandler.onRemove(cartItem) },
                        modifier = Modifier.constrainAs(closeButton) {
                            top.linkTo(productName.top)
                            end.linkTo(parent.end)
                            bottom.linkTo(price.top)
                        },
                    ) {
                        Icon(imageVector = Icons.Filled.Close, contentDescription = "Close")
                    }

                    ProductItemPrice(
                        price = cartItem.product.price * cartItem.quantity.value, // 수량 곱하기
                        priceFormat = KoreaPriceFormatter(),
                        modifier = Modifier.constrainAs(price) {
                            top.linkTo(closeButton.bottom, margin = 24.dp)
                            bottom.linkTo(quantitySelector.top)
                            end.linkTo(parent.end)
                        },
                    )

                    QuantitySelector(
                        quantity = cartItem.quantity,
                        quantityHandle = object : QuantityHandle {
                            override fun increase(quantity: Quantity) {
                                if (quantity.isMax) {
                                    cartScreenHandler.onMaxQuantityExceed(cartItem)
                                    return
                                }
                                cartScreenHandler.onIncrease(cartItem)
                            }

                            override fun decrease(quantity: Quantity) {
                                if (quantity.isMin) {
                                    cartScreenHandler.onMinQuantityExceed(cartItem)
                                    return
                                }
                                cartScreenHandler.onDecrease(cartItem)
                            }
                        },
                        modifier = Modifier.constrainAs(quantitySelector) {
                            top.linkTo(price.bottom)
                            end.linkTo(parent.end)
                            bottom.linkTo(parent.bottom, margin = 18.dp)
                        },
                    )
                }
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

        }

        CartScreen(
            cartItems = cartItems,
            cartScreenHandler = cartScreenHandler,
        )
    }
}

