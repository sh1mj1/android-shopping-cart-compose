package nextstep.shoppingcart.model

import nextstep.shoppingcart.component.Quantity

class CartRepository {
    private var _items: MutableList<CartProduct> = mutableListOf()
    val items: List<CartProduct> get() = _items.toList()

    fun add(cartProduct: CartProduct) {
        val found = _items.find {
            it.product == cartProduct.product
        }

        if (found == null) {
            _items.add(cartProduct)
            return
        }
        _items.indexOf(found).let { index ->
            _items[index] = found.copy(quantity = found.quantity + cartProduct.quantity)
        }


    }

    fun change(changedCartProduct: CartProduct) {
        val found = _items.find {
            it.product == changedCartProduct.product
        }

        if (found == null) {
            return
        }
        _items.indexOf(found).let { index ->
            _items[index] = changedCartProduct
        }
    }

    fun remove(cartProduct: CartProduct) {
        _items.removeIf { it.product == cartProduct.product }
    }

    companion object {
        private var instance: CartRepository? = null

        fun instance(): CartRepository {
            if (instance == null) {
                instance = CartRepository()
            }
            return instance ?: error("CartRepository is not initialized")
        }

        private const val TAG = "CartRepository"
    }

}

data class CartProduct(
    val product: Product,
    val quantity: Quantity,
)
