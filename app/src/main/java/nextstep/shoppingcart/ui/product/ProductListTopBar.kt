package nextstep.shoppingcart.ui.product

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun ProductListTopBar(
    modifier: Modifier = Modifier,
    onShoppingCartClicked: () -> Unit,
) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        colors = topAppBarColors(),
        title = {
            Text(text = "상품 목록")
        },
        actions = {
            IconButton(onClick = onShoppingCartClicked) {
                Icon(
                    imageVector = Icons.Filled.ShoppingCart,
                    contentDescription = "장바구니",
                )
            }
        },
    )
}
