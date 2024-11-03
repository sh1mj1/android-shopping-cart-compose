package nextstep.shoppingcart.ui.product.detail

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import nextstep.shoppingcart.model.ProductRepository

class ProductDetailActivity : ComponentActivity() {
    private val productRepository: ProductRepository by lazy {
        ProductRepository.instance()
    }

    private val productId: Int by lazy {
        intent.getIntExtra(PRODUCT_ID, -1)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d(TAG, "onCreate: productId=$productId")
        setContent {
            ProductDetailScreen(
                product = productRepository.product(id = productId),
                onBackClicked = ::finish,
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

        private const val TAG = "ProductDetailActivity"
    }
}
