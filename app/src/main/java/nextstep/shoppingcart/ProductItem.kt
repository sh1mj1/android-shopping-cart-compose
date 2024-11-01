package nextstep.shoppingcart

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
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
                .clickable(
                    enabled = true,
                ) {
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
) {
    Text(
        modifier = modifier,
        text = itemTitle,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        fontSize = 20.sp,
    )
}

@Composable
fun ProductItemPrice(
    modifier: Modifier = Modifier,
    price: Int,
) {
    Text(
        modifier = modifier,
        text = price.toString(),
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
