package nextstep.shoppingcart.ui.cart

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import nextstep.shoppingcart.model.CartRepository

class CartActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            var cartItems by remember {
                mutableStateOf(CartRepository.items)
            }

            CartScreen(
                onBackClicked = ::finish,
                cartItems = cartItems,
                onIncrease = { cartItem ->
                    CartRepository.addOne(cartItem.product)
                    cartItems = CartRepository.items
                },
                onDecrease = { cartItem ->
                    CartRepository.removeOne(cartItem.product)
                    cartItems = CartRepository.items
                },
                onMaxQuantityExceed = { cartItem ->
                    Toast.makeText(this, "최대 9개 까지 주문 가능합니다", Toast.LENGTH_SHORT).show()
                    cartItems = CartRepository.items
                },
                onMinQuantityExceed = { cartItem ->
                    CartRepository.removeAll(cartItem.product)
                    cartItems = CartRepository.items
                },
                onRemove = { cartItem ->
                    CartRepository.removeAll(cartItem.product)
                    cartItems = CartRepository.items
                }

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
