package nextstep.shoppingcart.model

import nextstep.shoppingcart.component.Quantity

object CartRepository {
    private val _items: MutableList<CartItem> = mutableListOf(
        CartItem(fakeProductItem(0), Quantity(1)),
        CartItem(fakeProductItem(1), Quantity(2)),
        CartItem(fakeProductItem(2), Quantity(3)),
    )
    val items: List<CartItem> get() = _items.toList()

    val totalPrice: Int get() = _items.sumOf { it.totalPrice }

    fun addOne(product: Product): List<CartItem> {
        val item = _items.find { it.product == product }
        if (item == null) {
            _items.add(CartItem(product, Quantity(1)))
        } else {
            val index = _items.indexOf(item)
            _items[index] = item.copy(
                quantity = item.quantity + 1,
            )
        }
        return items
    }

    fun removeOne(product: Product): List<CartItem> {
        _items.find { it.product == product }
            ?.let { item ->
                if (item.quantity.value > 1) {
                    val index = _items.indexOf(item)
                    _items[index] = item.copy(quantity = item.quantity - 1)
                } else {
                    _items.remove(item)
                }
            }
        return items
    }

    fun removeAll(product: Product): List<CartItem> {
        _items.removeAll { it.product == product }
        return items
    }
}
