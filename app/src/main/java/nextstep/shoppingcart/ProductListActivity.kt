package nextstep.shoppingcart

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

class ProductListActivity : ComponentActivity() {
    private val productRepository: ProductRepository by lazy {
        ProductRepository.instance()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShoppingCartTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    ProductListScreen(
                        products = productRepository.products(),
                        shoppingCartNavigation = {
                            Log.d("ProductListScreen", "ProductListScreen: shopping cart icon button clicked")
                        },
                        onProductClicked = { product ->
                            ProductDetailActivity.start(from = this, productId = product.id)
                        },
                    )
                }
            }
        }
    }
}
