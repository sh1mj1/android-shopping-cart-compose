package nextstep.shoppingcart.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme
import nextstep.signup.R

// overload the icon if u need
@Composable
fun QuantitySelector(
    modifier: Modifier = Modifier,
    initialQuantity: Quantity = Quantity(1),
    incrementIconImageVector: ImageVector = Icons.Filled.Add,
    @DrawableRes decrementIconPainterResource: Int = R.drawable.ic_minus,
    quantityChange: QuantityChange,
) {
    var quantity by remember {
        mutableStateOf(initialQuantity)
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = { quantity = quantityChange.onQuantityMinus(quantity) }) {
            Icon(painter = painterResource(id = decrementIconPainterResource), contentDescription = "decrease quantity")
        }

        Text(
            modifier = Modifier,
            text = quantity.value.toString(),
        )

        IconButton(onClick = { quantity = quantityChange.onQuantityPlus(quantity) }) {
            Icon(imageVector = incrementIconImageVector, contentDescription = "increase quantity")
        }
    }
}

interface QuantityChange {
    fun onQuantityMinus(quantity: Quantity): Quantity

    fun onQuantityPlus(quantity: Quantity): Quantity

    class CartItemQuantityChange : QuantityChange {
        override fun onQuantityMinus(quantity: Quantity): Quantity = quantity - 1

        override fun onQuantityPlus(quantity: Quantity): Quantity = quantity + 1
    }
}

@Preview(showBackground = true)
@Composable
private fun QuantitySelectorFilledPreview() {
    ShoppingCartTheme {
        QuantitySelector(
            initialQuantity = Quantity(20),
            incrementIconImageVector = Icons.Filled.Add,
            decrementIconPainterResource = R.drawable.ic_minus,
            quantityChange = QuantityChange.CartItemQuantityChange(),
        )
    }
}

@JvmInline
value class Quantity(val value: Int) {
    init {
        require(value in MIN..MAX) { "Quantity must be between 1 and 100" }
    }

    operator fun plus(other: Quantity): Quantity = Quantity(value + other.value)

    operator fun minus(other: Quantity): Quantity = Quantity(value - other.value)

    operator fun plus(other: Int): Quantity = Quantity(value + other)

    operator fun minus(other: Int): Quantity = Quantity(value - other)

    companion object {
        private const val MIN = 1
        private const val MAX = 100
    }
}
