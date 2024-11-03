package nextstep.shoppingcart.ui.product

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import nextstep.shoppingcart.model.Product
import nextstep.shoppingcart.model.fakeProductItem
import nextstep.shoppingcart.ui.KoreaPriceFormatter
import nextstep.shoppingcart.ui.PriceFormat
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme
import nextstep.signup.R

@Composable
fun ProductItem(
    modifier: Modifier = Modifier,
    product: Product,
    onProductClicked: (Product) -> Unit,
) {
    Column(
        modifier =
            modifier
                .clickable(enabled = true) {
                    onProductClicked(product)
                },
    ) {
        ProductItemImage(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
            url = product.imageUrl,
        )
        Spacer(modifier = Modifier.padding(4.dp))
        ProductItemTitle(
            modifier = Modifier.fillMaxWidth(),
            itemTitle = product.title,
        )
        Spacer(modifier = Modifier.padding(4.dp))
        ProductItemPrice(
            modifier = Modifier.fillMaxWidth(),
            price = product.price,
            priceFormat = KoreaPriceFormatter(),
        )
    }
}

@Composable
fun ProductItemImage(
    modifier: Modifier = Modifier,
    url: String,
) {
    AsyncImage(
        modifier = modifier,
        model = url,
        contentDescription = "product Image",
        placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
        error = painterResource(id = R.drawable.ic_launcher_background),
    )
}

@Composable
fun ProductItemTitle(
    modifier: Modifier = Modifier,
    itemTitle: String,
    fontSize: TextUnit = 20.sp,
) {
    Text(
        modifier = modifier,
        text = itemTitle,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        fontSize = fontSize,
    )
}

@Composable
fun ProductItemPrice(
    modifier: Modifier = Modifier,
    price: Int,
    fontSize: TextUnit = TextUnit.Unspecified,
    priceFormat: PriceFormat,
) {
    Text(
        modifier = modifier,
        text = priceFormat.format(price),
        fontSize = fontSize,
    )
}

@Preview(showBackground = true)
@Composable
private fun ProductItemPreview() {
    ShoppingCartTheme {
        ProductItem(
            modifier = Modifier.fillMaxSize(),
            product = fakeProductItem(0),
            onProductClicked = {},
        )
    }
}
