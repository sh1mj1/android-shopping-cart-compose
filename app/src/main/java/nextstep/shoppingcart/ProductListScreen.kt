package nextstep.shoppingcart

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.CollectionPreviewParameterProvider
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme
import nextstep.signup.R

@Composable
fun ProductListScreen() {
    LazyColumn(modifier = Modifier.fillMaxHeight()) {
        itemsIndexed(items = fakeProductItems(100)) { index: Int, product: Product ->
            Row(
                modifier = Modifier
                    .fillParentMaxWidth()
            ) {
                ProductItem(modifier = Modifier.padding(12.dp))
            }
        }

    }
}

@Preview
@Composable
private fun ProductListScreenPreview() {
    ShoppingCartTheme {
        ProductListScreen()
    }
}

@Composable
fun ProductItem(
    modifier: Modifier = Modifier,

    ) {
    Column {
        ProductItemImage(url = "https://picsum.photos/33")
        ProductItemTitle(itemTitle = "Item 1")
        ProductItemPrice(price = 1000)
    }
}


@Composable
fun ProductItemImage(
    modifier: Modifier = Modifier,
    url: String,
) {
    Image(
        painter = rememberAsyncImagePainter(
            model = url,
            placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
            error = painterResource(id = R.drawable.ic_launcher_background),
        ),
        contentDescription = "Image with placeholder",
        modifier = modifier.size(128.dp)
    )
}

@Composable
fun ProductItemTitle(
    modifier: Modifier = Modifier,
    itemTitle: String
) {
    Text(
        text = itemTitle,
        modifier = modifier,
    )
}

@Composable
fun ProductItemPrice(
    modifier: Modifier = Modifier,
    price: Int,
) {
    Text(
        text = price.toString(),
        modifier = modifier,
    )
}

@Preview
@Composable
private fun ProductItemPreview() {
    ShoppingCartTheme {
        Column {
            ProductItem()
        }
    }
}

data class Product(
    val title: String,
    val imageUrl: String,
    val price: Int,
)

fun fakeImageUrl(source: Int): String = "https://picsum.photos/$source"

class ProductItemPreviewParameter : CollectionPreviewParameterProvider<Product>(
    listOf<Product>(
        Product(
            title = "음료수",
            imageUrl = fakeImageUrl(200),
            price = 10000,
        ),
        Product(
            title = "과자",
            imageUrl = fakeImageUrl(201),
            price = 20000,
        ),
        Product(
            title = "땅콩",
            imageUrl = fakeImageUrl(202),
            price = 13000,
        ),
        Product(
            title = "커피",
            imageUrl = fakeImageUrl(203),
            price = 1000000,
        ),
    )
)

fun productItems(): List<Product> = listOf(
    Product(
        title = "eos",
        imageUrl = "http://www.bing.com/search?q=adhuc",
        price = 9768
    )
)

fun fakeProductItem(index: Int): Product = Product(
    title = "title$index",
    imageUrl = fakeImageUrl(index),
    price = 1000 * index,
)

fun fakeProductItems(count: Int): List<Product> = List(100) {
    fakeProductItem(index = it)
}