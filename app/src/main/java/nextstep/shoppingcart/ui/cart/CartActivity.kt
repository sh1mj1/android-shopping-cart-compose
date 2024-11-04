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
import nextstep.shoppingcart.model.CartItem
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
                cartItems = cartItems,
                cartScreenHandler = object : CartScreenHandler {
                    override fun onIncrease(cartItem: CartItem) {
                        CartRepository.addOne(cartItem.product)
                        cartItems = CartRepository.items
                    }

                    override fun onDecrease(cartItem: CartItem) {
                        CartRepository.removeOne(cartItem.product)
                        cartItems = CartRepository.items
                    }

                    override fun onRemove(cartItem: CartItem) {
                        CartRepository.removeAll(cartItem.product)
                        cartItems = CartRepository.items
                    }

                    override fun onMaxQuantityExceed(cartItem: CartItem) {
                        Toast.makeText(this@CartActivity, "최대 수량을 초과했습니다.", Toast.LENGTH_SHORT).show()
                    }

                    override fun onMinQuantityExceed(cartItem: CartItem) {
                        CartRepository.removeAll(cartItem.product)
                        cartItems = CartRepository.items
                    }

                    override fun onBackClicked(): Unit = finish()
                    override fun onOrder(cartItems: List<CartItem>) {
                        TODO("Not yet implemented")
                    }
                },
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
