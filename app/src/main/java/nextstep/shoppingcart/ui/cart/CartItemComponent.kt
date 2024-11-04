package nextstep.shoppingcart.ui.cart

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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

@Composable
fun CartItemComponent(
    modifier: Modifier = Modifier,
    cartItem: CartItem,
    cartItemHandler: CartItemHandler,
) {
    ConstraintLayout(
        modifier = modifier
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
            onClick = { cartItemHandler.onRemove(cartItem) },
            modifier = Modifier.constrainAs(closeButton) {
                top.linkTo(productName.top)
                end.linkTo(parent.end)
                bottom.linkTo(price.top)
            },
        ) {
            Icon(imageVector = Icons.Filled.Close, contentDescription = "Remove Item")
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
                    if (cartItem.quantity.isMax) {
                        cartItemHandler.onMaxQuantityExceed(cartItem)
                        return
                    }
                    cartItemHandler.onIncrease(cartItem)
                }

                override fun decrease(quantity: Quantity) {
                    if (cartItem.quantity.isMin) {
                        cartItemHandler.onMinQuantityExceed(cartItem)
                        return
                    }
                    cartItemHandler.onDecrease(cartItem)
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


@Preview(showBackground = true)
@Composable
private fun CartItemPreview() {
    ShoppingCartTheme {
        var cartItemState by remember {
            mutableStateOf(CartItem(fakeProductItem(10), Quantity(1)))
        }

        CartItemComponent(
            cartItem = cartItemState,
            cartItemHandler = object : CartItemHandler {
                override fun onIncrease(cartItem: CartItem) {
                    cartItemState = cartItemState.copy(quantity = cartItem.quantity + 1)
                }

                override fun onDecrease(cartItem: CartItem) {
                    cartItemState = cartItemState.copy(quantity = cartItem.quantity - 1)
                }

                override fun onRemove(cartItem: CartItem) {
                    cartItemState = cartItemState.copy(
                        product = cartItem.product.copy(
                            title = "removed.",
                        )
                    )
                }

                override fun onMaxQuantityExceed(cartItem: CartItem) {
                    cartItemState = cartItemState.copy(
                        product = cartItem.product.copy(
                            title = "exceed max quantity.",
                        )
                    )
                }

                override fun onMinQuantityExceed(cartItem: CartItem) {
                    cartItemState = cartItemState.copy(
                        product = cartItem.product.copy(
                            title = "exceed min quantity.",
                        )
                    )
                }
            },
        )
    }
}
