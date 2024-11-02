package nextstep.shoppingcart.presentation.cart

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class CartActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CartScreen(
                onBackClicked = ::finish,
            )
        }
    }

    companion object {
        fun start(from: ComponentActivity) {
            from.startActivity(intent(from))
        }

        private fun intent(activity: ComponentActivity): Intent = Intent(activity, CartActivity::class.java)
    }
}
