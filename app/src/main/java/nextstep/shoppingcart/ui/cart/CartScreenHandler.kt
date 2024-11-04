package nextstep.shoppingcart.ui.cart

import nextstep.shoppingcart.model.CartItem

interface CartScreenHandler : CartItemHandler {
    fun onBackClicked()
    fun onOrder(cartItems: List<CartItem>)
}
