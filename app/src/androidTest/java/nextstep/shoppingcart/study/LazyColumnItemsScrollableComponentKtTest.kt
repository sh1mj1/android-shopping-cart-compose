package nextstep.shoppingcart.study

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performScrollToNode
import org.junit.Rule
import org.junit.Test

class LazyColumnItemsScrollableComponentKtTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun lazyColumnDisplaysAllItems() {
        // Given: A list of people
        val personList = personList()

        // When: Setting the content of the test to use our composable
        composeTestRule.setContent {
            LazyColumnItemsScrollableComponent(personList)
        }

        // Then: Each person's name should be displayed
        personList.forEach { person ->
            composeTestRule.onNodeWithText(person.name).assertIsDisplayed()
        }
    }

    @Test
    fun lazyColumnScrollable() {
        // Given: A large list of people
        val personList = personList()

        // When: Setting the content of the test to use our composable
        composeTestRule.setContent {
            LazyColumnItemsScrollableComponent(personList)
        }

        // Then: Perform scroll and check if an item towards the end is displayed
        composeTestRule.onNodeWithText("Joe Defoe").assertDoesNotExist() // Initially not visible

        // Perform scroll action
        composeTestRule.onRoot().performScrollToNode(hasText("Joe Defoe"))

        // Check that the item is now visible after scrolling
        composeTestRule.onNodeWithText("Joe Defoe").assertIsDisplayed()
    }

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

    @Test
    fun lazyColumnComposesItemsOnScroll() {
        // Given: A list of people
        val personList = List(100) { index -> Person(name = "Person $index", age = index) }

        // When: Set LazyColumn content for testing and scroll
        composeTestRule.setContent {
            LazyColumnItemsScrollableComponent(personList)
        }

        // Check if an item far down the list is not initially displayed
        composeTestRule.onNodeWithText("Person 99").assertDoesNotExist()

        // Perform scroll action to the bottom
        composeTestRule.onRoot().performScrollToNode(hasText("Person 99"))

        // Then: The item at the bottom should now be displayed
        composeTestRule.onNodeWithText("Person 99").assertIsDisplayed()
    }
}