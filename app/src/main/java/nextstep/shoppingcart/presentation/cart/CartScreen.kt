package nextstep.shoppingcart.presentation.cart

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import nextstep.shoppingcart.component.BackNavigationTopBar
import nextstep.shoppingcart.study.ScrollContent
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(onBackClicked: () -> Unit) {
    Scaffold(
        topBar = {
            BackNavigationTopBar(onBackClick = onBackClicked, label = "장바구니")
        },
    ) { innerPadding ->
        ScrollContent(innerPadding = innerPadding)
    }
}

@Preview
@Composable
private fun CartScreenPreview() {
    ShoppingCartTheme {
        CartScreen(
            onBackClicked = { },
        )
    }
}
