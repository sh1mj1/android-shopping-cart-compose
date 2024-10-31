package nextstep.shoppingcart.study

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
fun LazyColumnItemsScrollableComponent(
    modifier: Modifier = Modifier,
    people: List<Person>,
) {
    /**
     * LazyColumn 은 현재 보이는 아이템만 compose하고 배치하는 수직 스크롤링 목록입니다.
     * RecyclerView 와 매우 유사합니다. VerticalScroller(과거 컴포즈에서 쓰던 버전)보다 최적화되어 있습니다.
     */
    LazyColumn(modifier = Modifier.fillMaxHeight()) {
        itemsIndexed(items = people) { _, person ->
            Row(modifier = Modifier.fillParentMaxWidth()) {
                Card(
                    shape = RoundedCornerShape(4.dp),
                    modifier =
                        Modifier
                            .fillParentMaxWidth()
                            .padding(16.dp),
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

@Preview
@Composable
private fun LazyColumnItemsScrollableComponentPreview() {
    LazyColumnItemsScrollableComponent(
        people = people(),
    )
}

data class Person(
    val name: String,
    val age: Int,
    val profilePictureUrl: String? = null,
)

fun threePeople(): List<Person> = people().take(3)

fun people() =
    listOf(
        Person("Grace Hopper", 25),
        Person("Ada Lovelace", 29),
        Person("John Smith", 28),
        Person("Elon Musk", 41),
        Person("Will Smith", 31),
        Person("Robert James", 42),
        Person("Anthony Curry", 91),
        Person("Kevin Jackson", 22),
        Person("Robert Curry", 1),
        Person("John Curry", 9),
        Person("John Smith", 28),
        Person("Elon Musk", 41),
        Person("Will Smith", 31),
        Person("Robert James", 42),
        Person("Anthony Curry", 91),
        Person("Kevin Jackson", 22),
        Person("Robert Curry", 1),
        Person("John Curry", 9),
        Person("Ada Jackson", 2),
        Person("Joe Defoe", 35),
    )
