package nextstep.shoppingcart.component

interface OnQuantityChangeHandler {
    fun onUpdated(updatedQuantity: Quantity)

    fun onMaxExceed()

    fun onMinExceed()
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
}
