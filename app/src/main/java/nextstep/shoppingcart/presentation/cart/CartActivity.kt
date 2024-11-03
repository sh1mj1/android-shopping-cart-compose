package nextstep.shoppingcart.presentation.cart

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import nextstep.shoppingcart.component.Quantity
import nextstep.shoppingcart.model.CartProduct
import nextstep.shoppingcart.model.CartRepository
import nextstep.shoppingcart.model.fakeProductItem

class CartActivity : ComponentActivity() {
    private val cartRepository by lazy {
        CartRepository.instance()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var cartProducts by remember {
                mutableStateOf(cartRepository.items)
            }

            val onQuantityChange = { changedCartProduct: CartProduct ->
                cartRepository.change(changedCartProduct)
                cartProducts = cartRepository.items
            }

            val onRemove = { cartProduct: CartProduct ->
                cartRepository.remove(cartProduct)
                cartProducts = cartRepository.items
            }
            val onMaxQuantityExceed = { cartProduct: CartProduct ->
                Toast.makeText(this, "상품의 최대 개수는 9개 까지입니다.", Toast.LENGTH_SHORT).show()
            }
            val onMinQuantityExceed = { cartProduct: CartProduct ->
                onRemove(cartProduct)
            }

            CartScreen(
                onBackClicked = ::finish,
                cartProducts = cartProducts,
                onQuantityChange = onQuantityChange,
                onMaxQuantityExceed = onMaxQuantityExceed,
                onMinQuantityExceed = onMinQuantityExceed,
                onRemove = onRemove,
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
