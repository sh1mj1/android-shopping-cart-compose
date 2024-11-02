package nextstep.shoppingcart.presentation

import java.text.NumberFormat
import java.util.Locale

interface PriceFormat {
    fun format(price: Int): String
}

class KoreaPriceFormatter : PriceFormat {
    override fun format(price: Int): String =
        NumberFormat.getCurrencyInstance(Locale.KOREA)
            .format(price).replace("₩", "") + "원"
}
