package nextstep.shoppingcart.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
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
    quantity: Quantity = Quantity(1),
    incrementIconImageVector: ImageVector = Icons.Filled.Add,
    @DrawableRes decrementIconPainterResource: Int = R.drawable.ic_minus,
    quantityHandle: QuantityHandle,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = { quantityHandle.decrease(quantity) }) {
            Icon(painter = painterResource(id = decrementIconPainterResource), contentDescription = "decrease quantity")
        }

        Text(
            modifier = Modifier,
            text = quantity.value.toString(),
        )

        IconButton(onClick = { quantityHandle.increase(quantity) }) {
            Icon(imageVector = incrementIconImageVector, contentDescription = "increase quantity")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuantitySelectorFilledPreview() {
    ShoppingCartTheme {
        var quantity by remember { mutableStateOf(Quantity(1)) }
        var message by remember { mutableStateOf("INIT") }

        val quantityChangeHandle =
            remember {
                CartItemQuantityHandle(
                    onQuantityChangeHandler =
                        object : OnQuantityChangeHandler {
                            override fun onUpdated(updatedQuantity: Quantity) {
                                quantity = updatedQuantity
                            }

                            override fun onMaxExceed() {
                                message = "Max Quantity Exceed"
                            }

                            override fun onMinExceed() {
                                message = "Min Quantity Exceed"
                            }

                            override fun onRemove() {
                                TODO("Not yet implemented")
                            }
                        },
                )
            }

        Column {
            QuantitySelector(
                quantity = quantity,
                incrementIconImageVector = Icons.Filled.Add,
                decrementIconPainterResource = R.drawable.ic_minus,
                quantityHandle = quantityChangeHandle,
            )
            Text(text = message)
        }
    }
}
