package nextstep.shoppingcart.component

interface OnQuantityChangeHandler {
    fun onUpdated(updatedQuantity: Quantity)

    fun onMaxExceed()

    fun onMinExceed()

    fun onRemove()
}

class CartItemQuantityChangeHandler : OnQuantityChangeHandler {
    override fun onUpdated(updatedQuantity: Quantity) {
        TODO("Not yet implemented")
    }

    override fun onMaxExceed() {
        TODO("Not yet implemented")
    }

    override fun onMinExceed() {
        TODO("Not yet implemented")
    }

    override fun onRemove() {
        TODO("Not yet implemented")
    }
}
