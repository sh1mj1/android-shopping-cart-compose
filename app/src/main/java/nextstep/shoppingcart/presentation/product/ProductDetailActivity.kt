package nextstep.shoppingcart.presentation.product

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.model.CartProduct
import nextstep.shoppingcart.model.CartRepository
import nextstep.shoppingcart.model.ProductRepository

class ProductDetailActivity : ComponentActivity() {
    private val productRepository: ProductRepository by lazy {
        ProductRepository.instance()
    }
    private val cartRepository: CartRepository by lazy {
        CartRepository.instance()
    }

    private val productId: Int by lazy {
        intent.getIntExtra(PRODUCT_ID, -1)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductDetailScreen(
                product = productRepository.product(id = productId),
                onBackClicked = ::finish,
                onAddCart = {
                    cartRepository.add(
                        CartProduct(it, Quantity(1))
                    )
                    Log.d(TAG, "Add to cart: $it")
                }
            )
        }
    }

    companion object {
        private const val PRODUCT_ID = "productId"

        fun start(
            from: ComponentActivity,
            productId: Int,
        ) {
            from.startActivity(intent(from, productId))
        }

        private fun intent(
            activity: ComponentActivity,
            productId: Int,
        ): Intent =
            Intent(activity, ProductDetailActivity::class.java).apply {
                putExtra(PRODUCT_ID, productId)
            }
    }
}

private const val TAG = "ProductDetailActivity"
