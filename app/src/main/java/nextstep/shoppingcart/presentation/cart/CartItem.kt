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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import nextstep.shoppingcart.component.QuantityChange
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
    cartItem: CartProduct,
) {
    ConstraintLayout(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(18.dp)
                .border(
                    border =
                        BorderStroke(
                            width = 1.dp,
                            color = Color.LightGray,
                        ),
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
            modifier =
                Modifier.constrainAs(productName) {
                    top.linkTo(parent.top, margin = 18.dp)
                    start.linkTo(parent.start, margin = 18.dp)
                    bottom.linkTo(productImage.top)
                },
        )

        ProductItemImage(
            url = cartItem.product.imageUrl,
            modifier =
                Modifier.constrainAs(productImage) {
                    top.linkTo(productName.bottom, margin = 6.dp)
                    start.linkTo(productName.start)
                    bottom.linkTo(quantitySelector.bottom)
                },
        )

        IconButton(
            onClick = { Log.d("CartItem", "CartItem: close") },
            modifier =
                Modifier.constrainAs(closeButton) {
                    top.linkTo(productName.top)
                    end.linkTo(parent.end)
                    bottom.linkTo(price.top)
                },
        ) {
            Icon(imageVector = Icons.Filled.Close, contentDescription = "Close")
        }

        // TODO: 이 가격이 quantity 까지 곱한 가격인가?
        ProductItemPrice(
            price = cartItem.product.price,
            priceFormat = KoreaPriceFormatter(),
            modifier =
                Modifier.constrainAs(price) {
                    top.linkTo(closeButton.bottom, margin = 24.dp)
                    bottom.linkTo(quantitySelector.top)
                    end.linkTo(parent.end)
                },
        )

        QuantitySelector(
            quantityChange = QuantityChange.CartItemQuantityChange(),
            modifier =
                Modifier
                    .constrainAs(quantitySelector) {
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
        CartItem(
            cartItem =
                CartProduct(
                    product = fakeProductItem(index = 1),
                    quantity = 1,
                ),
        )
    }
}
