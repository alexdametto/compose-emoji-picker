package dev.alexdametto.compose_emoji_picker.presentation

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import dev.alexdametto.compose_emoji_picker.common.TestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class EmojiPickerCompatibilityTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun picker_opens() {
        composeTestRule.setContent {
            EmojiPicker(
                open = true,
                onClose = { },
                onEmojiSelected = { }
            )
        }

        composeTestRule.onNodeWithTag(TestTags.EMOJI_PICKER).assertExists()
        composeTestRule.onNodeWithTag(TestTags.SEARCH_BAR).assertExists()
    }
}
