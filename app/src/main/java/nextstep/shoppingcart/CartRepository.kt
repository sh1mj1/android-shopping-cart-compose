package nextstep.shoppingcart

class CartRepository {
    fun cartItems(): List<CartItem> = cartItems

    companion object {
        private var instance: CartRepository? = null

        private val cartItems = mutableListOf<CartItem>()

        fun instance(): CartRepository {
            if (instance == null) {
                instance = CartRepository()
            }
            return instance ?: error("CartRepository is not initialized")
        }
    }
}

data class CartItem(
    val product: Product,
    val quantity: Int,
)
