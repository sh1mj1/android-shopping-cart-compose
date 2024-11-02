package nextstep.shoppingcart.study.constrinat

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import nextstep.shoppingcart.ui.theme.ShoppingCartTheme
import nextstep.signup.R

@Composable
fun SimpleConstraintLayoutComponent() {
    Card(
        modifier =
            Modifier
                .height(120.dp)
                .fillMaxWidth()
                .padding(8.dp),
        shape = RoundedCornerShape(4.dp),
    ) {
        // constraintlayout 은 자식 요소들을 제약 조건에 따라 배치하는 composable 입니다.
        ConstraintLayout {
            // constriant 을 지정하기 위해서는 createRefs 를 사용합니다.
            // 이 함수는 ConstrainedLayoutReference 를 생성하는데, 이것을 composable 레이아웃에 할당합니다.
            // 이러한 제약 조건을 적용하기 위해, 이러한 참조를 참조하여 해당 composable 에 제약 조건을 부과합니다.
            val (title, subtitle, image) = createRefs()

            Text(
                "Title",
                style =
                    TextStyle(
                        fontFamily = FontFamily.Serif,
                        fontWeight =
                            FontWeight.W900,
                        fontSize = 14.sp,
                    ),
                modifier =
                    Modifier.constrainAs(title) {
                        // Constraint the left edge of title to the right edge of the image
                        // and add a margin of 16dp
                        start.linkTo(image.end, margin = 16.dp)
                        // Constraint the top edge of title to the top edge of the image
                        top.linkTo(image.top)
                    },
            )
            Text(
                "Subtitle",
                style =
                    TextStyle(
                        fontFamily = FontFamily.Serif,
                        fontWeight =
                            FontWeight.W900,
                        fontSize = 14.sp,
                    ),
                modifier =
                    Modifier.constrainAs(subtitle) {
                        // Constraint the bottom edge of subtitle to the bottom edge of the image
                        bottom.linkTo(image.bottom)
                        // Constraint the start/left edge of subtitle to the right/end edge of the
                        // image and add a margin on 16.dp
                        start.linkTo(image.end, margin = 16.dp)
                    },
            )
            Column(
                modifier =
                    Modifier
                        .height(72.dp)
                        .width(72.dp)
                        .constrainAs(image) {
                            // We want to vertically center the image tag
                            centerVerticallyTo(parent)
                            // Constraint the left edge of image to the left edge of the parent
                            // and add a margin of 16dp
                            start.linkTo(parent.start, margin = 16.dp)
                        },
            ) {
                // Image is a pre-defined composable that lays out and draws a given [ImageBitmap].
                Image(painterResource(R.drawable.ic_launcher_foreground), contentDescription = null)
            }
        }
    }
}

@Preview
@Composable
private fun SimpleConstraintLayoutComponentPreview() {
    ShoppingCartTheme {
        SimpleConstraintLayoutComponent()
    }
}
