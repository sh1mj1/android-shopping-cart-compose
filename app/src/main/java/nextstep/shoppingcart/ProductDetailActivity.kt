package nextstep.shoppingcart

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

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
            ProductDetailScreen(product = productRepository.product(id = productId))
        }
    }

    companion object {
        private const val PRODUCT_ID = "productId"

        fun start(
            activity: ComponentActivity,
            productId: Int,
        ) {
            activity.startActivity(intent(activity, productId))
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
