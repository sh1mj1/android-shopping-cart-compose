package nextstep.shoppingcart.ui.cart

import nextstep.shoppingcart.model.CartItem

interface CartScreenHandler {
    fun onIncrease(cartItem: CartItem)
    fun onDecrease(cartItem: CartItem)
    fun onRemove(cartItem: CartItem)
    fun onMaxQuantityExceed(cartItem: CartItem)
    fun onMinQuantityExceed(cartItem: CartItem)
    fun onBackClicked()
}
