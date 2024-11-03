package nextstep.shoppingcart.presentation.cart

import android.util.Log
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
import nextstep.shoppingcart.component.CartItemQuantityChange
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.component.QuantitySelector
import nextstep.shoppingcart.model.CartProduct
import nextstep.shoppingcart.model.ProductItemImage
import nextstep.shoppingcart.model.ProductItemPrice
import nextstep.shoppingcart.model.ProductItemTitle
import nextstep.shoppingcart.model.fakeProductItem
import nextstep.shoppingcart.presentation.KoreaPriceFormatter
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

@Composable
fun CartItem(
    modifier: Modifier = Modifier,
    cartProduct: CartProduct,
    onQuantityChange: (Quantity) -> Unit,
    onMaxQuantityExceed: () -> Unit,
    onMinQuantityExceed: () -> Unit,
    onRemove: () -> Unit = {},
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
            itemTitle = cartProduct.product.title,
            fontSize = 20.sp,
            modifier = Modifier.constrainAs(productName) {
                top.linkTo(parent.top, margin = 18.dp)
                start.linkTo(parent.start, margin = 18.dp)
                bottom.linkTo(productImage.top)
            },
        )

        ProductItemImage(
            url = cartProduct.product.imageUrl,
            modifier = Modifier.constrainAs(productImage) {
                top.linkTo(productName.bottom, margin = 6.dp)
                start.linkTo(productName.start)
                bottom.linkTo(quantitySelector.bottom)
            },
        )

        IconButton(
            onClick = {
                Log.d("CartItem", "CartItem: close")
                onRemove()
            },
            modifier = Modifier.constrainAs(closeButton) {
                top.linkTo(productName.top)
                end.linkTo(parent.end)
                bottom.linkTo(price.top)
            },
        ) {
            Icon(imageVector = Icons.Filled.Close, contentDescription = "Close")
        }

        ProductItemPrice(
            price = cartProduct.product.price * cartProduct.quantity.value, // 수량 곱하기
            priceFormat = KoreaPriceFormatter(),
            modifier = Modifier.constrainAs(price) {
                top.linkTo(closeButton.bottom, margin = 24.dp)
                bottom.linkTo(quantitySelector.top)
                end.linkTo(parent.end)
            },
        )

        QuantitySelector(
            quantity = cartProduct.quantity,
            quantityChange = CartItemQuantityChange(
                onQuantityUpdated = { newQuantity ->
                    onQuantityChange(newQuantity)
                },
                onMaxQuantityExceed = onMaxQuantityExceed,
                onMinQuantityExceed = onMinQuantityExceed,
            ),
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
        var cartProduct by remember {
            mutableStateOf(CartProduct(fakeProductItem(10), Quantity(1)))
        }

        val onQuantityChange = { newQuantity: Quantity ->
            cartProduct = cartProduct.copy(quantity = newQuantity)
            cartProduct = cartProduct.copy(
                product = cartProduct.product.copy(title = "Quantity Changed"),
            )
        }

        val onRemove = {
            cartProduct = cartProduct.copy(
                product = cartProduct.product.copy(title = "Removed"),
            )
        }


        val onMaxQuantityExceed = {
            cartProduct = cartProduct.copy(
                product = cartProduct.product.copy(title = "Max Quantity Exceed"),
            )
        }

        val onMinQuantityExceed = {
            cartProduct = cartProduct.copy(
                product = cartProduct.product.copy(title = "Min Quantity Exceed"),
            )
        }

        CartItem(
            cartProduct = cartProduct,
            onQuantityChange = { onQuantityChange(it) },
            onMaxQuantityExceed = onMaxQuantityExceed,
            onMinQuantityExceed = onMinQuantityExceed,
            onRemove = { onRemove() },
        )
    }
}
