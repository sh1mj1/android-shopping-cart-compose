package nextstep.shoppingcart.study

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performScrollToNode
import org.junit.Rule
import org.junit.Test

class LazyColumnItemsScrollableComponentKtTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    // test: three items are displayed on the screen at once
    // can fail if the screen has a small height or the item size is too large
    @Test
    fun lazyColumnDisplaysThreeItems() {
        // Given: A list of people
        val people = threePeople()

        // When: Setting the content of the test to use our composable
        composeTestRule.setContent {
            LazyColumnItemsScrollableComponent(people = people)
        }

        // Then: Each person's name should be displayed
        people.forEach { person ->
            composeTestRule.onNodeWithText(person.name).assertIsDisplayed()
        }
    }

    // test: scroll to the specific node
    @Test
    fun lazyColumnScrollable() {
        // Given: A large list of people
        val people = people()

        // When: Setting the content of the test to use our composable
        composeTestRule.setContent {
            LazyColumnItemsScrollableComponent(people = people)
        }

        // Then: Perform scroll and check if an item towards the end is displayed
        composeTestRule.onNodeWithText("John Curry").assertDoesNotExist() // Initially not visible

        // Perform scroll action to the specific node
        composeTestRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText("John Curry"))

        // Check that the item is now visible after scrolling
        composeTestRule.onNodeWithText("John Curry").assertIsDisplayed()
    }

    // test: lazy column only composes visible items
    @Test
    fun lazyColumnOnlyComposesVisibleItems() {
        // Given: A list of people for testing
        val personList = List(100) { index -> Person(name = "Person $index", age = index) }

        // Tracking composition count
        var compositionCount = 0
        composeTestRule.setContent {
            LazyColumn(modifier = Modifier.fillMaxHeight()) {
                itemsIndexed(personList) { _, person ->
                    compositionCount++ // Increase count on each composition
                    Text(person.name)
                }
            }
        }

        // Then: Initially, only a limited number of items should be composed
        assert(compositionCount < personList.size) { "LazyColumn composed too many items: $compositionCount" }
    }

    // test: lazy column composes items on scroll
    @Test
    fun lazyColumnComposesItemsOnScroll() {
        // Given: A list of people
        val people = List(100) { index -> Person(name = "Person $index", age = index) }

        // When: Set LazyColumn content for testing and scroll
        composeTestRule.setContent {
            LazyColumnItemsScrollableComponent(
                modifier = Modifier.testTag("LazyColumn"),
                people = people,
            )
        }

        // Check if an item far down the list is not initially displayed
        composeTestRule.onNodeWithText("Person 99").assertDoesNotExist()

        // Perform scroll action to the bottom
        composeTestRule.onNode(hasScrollToIndexAction())
            .performScrollToIndex(99)

        composeTestRule.onNodeWithText("Person 99").assertIsDisplayed()
    }
}
