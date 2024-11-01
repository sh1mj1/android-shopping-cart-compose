package nextstep.shoppingcart

import android.util.Log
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
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

@Composable
fun ProductListScreen(shoppingCartNavigation: () -> Unit) {
    Scaffold(
        modifier = Modifier.fillMaxWidth(),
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
            itemsIndexed(items = fakeProductItems(count = 100)) { _, product ->
                ProductItem(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                    product = product,
                    onProductClicked = {
                        Log.d("ProductItem", "ProductItem: $product clicked")
                    },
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
            shoppingCartNavigation = {
                Log.d("ProductListScreen", "ProductListScreen: shopping cart icon button clicked")
            },
        )
    }
}
