package nextstep.shoppingcart.component

interface QuantityHandle {
    fun increase(quantity: Quantity)

    fun decrease(quantity: Quantity)
}

class CartItemQuantityHandle(
    private val onQuantityChangeHandler: OnQuantityChangeHandler,
) : QuantityHandle {
    override fun increase(quantity: Quantity) {
        if (quantity.isMax) {
            onQuantityChangeHandler.onMaxExceed()
            return
        }
        onQuantityChangeHandler.onUpdated(quantity + 1)
    }

    override fun decrease(quantity: Quantity) {
        if (quantity.isMin) {
            onQuantityChangeHandler.onMinExceed()
            return
        }
        onQuantityChangeHandler.onUpdated(quantity - 1)
    }
}
