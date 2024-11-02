package nextstep.shoppingcart.component
interface QuantityChange {
    fun onQuantityMinus(quantity: Quantity)

    fun onQuantityPlus(quantity: Quantity)

}

class CartItemQuantityChange(
    private val onQuantityUpdated: (Quantity) -> Unit
) : QuantityChange {
    override fun onQuantityMinus(quantity: Quantity) {
        val newQuantity = quantity - 1
        onQuantityUpdated(newQuantity)
    }

    override fun onQuantityPlus(quantity: Quantity) {
        val newQuantity = quantity + 1
        onQuantityUpdated(newQuantity)
    }
}