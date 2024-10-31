package nextstep.shoppingcart.study

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun VerticalScrollableComponent(people: List<Person>) {
    //  스크롤 상태를 기억하고, 스크롤 위치와 같은 상태를 제어할 수 있도록 scrollState를 제공
    val scrollState = rememberScrollState()
    Column(
        // LazyColumn과는 달리 모든 아이템을 즉시 구성
        modifier =
            Modifier.scrollable(
                state = scrollState,
                orientation = Orientation.Vertical,
            ),
    ) {
        for ((index, person) in people.withIndex()) {
            Row(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
            ) {
                Card(
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        person.name,
                        style =
                            TextStyle(
                                color = Color.Black,
                                fontSize = 20.sp,
                                textAlign = TextAlign.Center,
                            ),
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun VerticalScrollableComponent() {
    VerticalScrollableComponent(people = people())
}
