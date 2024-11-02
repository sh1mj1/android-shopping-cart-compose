package nextstep.shoppingcart.presentation.product

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import nextstep.shoppingcart.component.BackNavigationTopBar
import nextstep.shoppingcart.model.Product
import nextstep.shoppingcart.model.ProductItemImage
import nextstep.shoppingcart.model.ProductItemTitle
import nextstep.shoppingcart.model.fakeProductItem
import nextstep.shoppingcart.presentation.KoreaPriceFormatter
import nextstep.shoppingcart.presentation.PriceFormat
import nextstep.shoppingcart.ui.theme.Blue50
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    product: Product,
    onBackClicked: () -> Unit,
) {
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            BackNavigationTopBar(
                label = "상품 상세",
                onBackClick = onBackClicked,
            )
        },
    ) { innerPadding ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(
                        state = scrollState,
                    ),
        ) {
            ProductItemImage(
                url = product.imageUrl,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f),
            )
            ProductItemTitle(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                itemTitle = product.title,
                fontSize = 24.sp,
            )
            HorizontalDivider()

            ProductDetailPrice(
                product = product,
                label = "금액",
                priceFormat = KoreaPriceFormatter(),
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
            )

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = {
                    Log.d("TextButton", "ProductDetailScreen: put in the cart")
                },
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .background(color = Blue50)
                        .padding(4.dp),
            ) {
                Text(
                    text = "장바구니 담기",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

@Composable
private fun ProductDetailPrice(
    modifier: Modifier = Modifier,
    product: Product,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.SpaceBetween,
    label: String,
    priceFormat: PriceFormat,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = horizontalArrangement,
    ) {
        Text(text = label, fontSize = 20.sp)
        Text(text = priceFormat.format(product.price), fontSize = 20.sp)
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun ProductDetailTopBar() {
    TopAppBar(
        title = { Text(text = "상품 상세", fontSize = 20.sp) },
        colors = topAppBarColors(),
        navigationIcon = {
            IconButton(onClick = {
                Log.d("ProductDetailScreen", "ProductDetailScreen: navigated")
            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back Button",
                )
            }
        },
    )
}

@Preview
@Composable
private fun ProductDetailScreenPreview() {
    ShoppingCartTheme {
        ProductDetailScreen(
            product = fakeProductItem(0),
            onBackClicked = {},
        )
    }
}
