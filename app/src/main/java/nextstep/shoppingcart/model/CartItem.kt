package nextstep.shoppingcart.model

import nextstep.shoppingcart.component.Quantity

data class CartItem(
    val product: Product,
    val quantity: Quantity,
) {
    val totalPrice: Int get() = product.price * quantity.value
}
