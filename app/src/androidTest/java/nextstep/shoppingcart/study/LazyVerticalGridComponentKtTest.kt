package nextstep.shoppingcart.study

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import org.junit.Rule
import org.junit.Test

class LazyVerticalGridComponentKtTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun lazyGridScrollsToDisplayLastItem() {
        // Given: A list of people
        val people = List(50) { index -> Person(name = "Person $index", age = index) }

        // When: Set the content for the LazyVerticalGridComponent
        composeTestRule.setContent {
            LazyVerticalGridComponent(people = people)
        }

        // Then: Scroll to the last item and assert it is displayed
        // Should not be visible initially
        composeTestRule.onNodeWithText("Person 49").assertDoesNotExist()

        // Perform scroll action until the last item is displayed
        composeTestRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText("Person 49"))

        // Verify the item is now visible after scrolling
        composeTestRule.onNodeWithText("Person 49").assertIsDisplayed()
    }
}
