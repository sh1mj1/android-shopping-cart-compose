package nextstep.shoppingcart.model

import nextstep.shoppingcart.component.Quantity

class CartRepository {
    fun cartItems(): List<CartProduct> = cartItems

    companion object {
        private var instance: CartRepository? = null

        private val cartItems = mutableListOf<CartProduct>()

        fun instance(): CartRepository {
            if (instance == null) {
                instance = CartRepository()
            }
            return instance ?: error("CartRepository is not initialized")
        }
    }
}

data class CartProduct(
    val product: Product,
    val quantity: Quantity,
)
