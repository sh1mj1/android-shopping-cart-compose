package nextstep.shoppingcart.presentation.product

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nextstep.shoppingcart.component.ProductListTopBar
import nextstep.shoppingcart.model.Product
import nextstep.shoppingcart.model.ProductItem
import nextstep.shoppingcart.model.fakeProductItems
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

@Composable
fun ProductListScreen(
    products: List<Product>,
    shoppingCartNavigation: () -> Unit,
    onProductClicked: (Product) -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            ProductListTopBar(
                onShoppingCartClicked = shoppingCartNavigation,
            )
        },
    ) { innerPadding ->
        LazyVerticalGrid(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            columns = GridCells.Fixed(2),
        ) {
            itemsIndexed(items = products) { _, product ->
                ProductItem(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                    product = product,
                    onProductClicked = onProductClicked,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductListScreenPreview() {
    ShoppingCartTheme {
        ProductListScreen(
            products = fakeProductItems(count = 10),
            shoppingCartNavigation = {},
            onProductClicked = {},
        )
    }
}
