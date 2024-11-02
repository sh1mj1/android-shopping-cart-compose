package nextstep.shoppingcart.component

interface QuantityChange {
    fun onQuantityMinus(quantity: Quantity)

    fun onQuantityPlus(quantity: Quantity)

}

class CartItemQuantityChange(
    private val onQuantityUpdated: (Quantity) -> Unit,
    private val onMaxQuantityExceed: () -> Unit,
    private val onMinQuantityExceed: () -> Unit,
) : QuantityChange {
    override fun onQuantityMinus(quantity: Quantity) {
        if (quantity.isMin()) {
            onMinQuantityExceed()
            return
        }
        onQuantityUpdated(quantity - 1)
    }

    override fun onQuantityPlus(quantity: Quantity) {
        if (quantity.isMax()) {
            onMaxQuantityExceed()
            return
        }
        onQuantityUpdated(quantity + 1)
    }
}