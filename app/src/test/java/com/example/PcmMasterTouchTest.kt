package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.content.PcmCurriculum
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PcmMasterTouchTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun curriculumLoadsAndAll61ChaptersPresent() {
        assertEquals(61, PcmCurriculum.allChapters.size)
        assertTrue(PcmCurriculum.allFormulas.isNotEmpty())
        assertTrue(PcmCurriculum.allQuestions.isNotEmpty())
    }

    @Test
    fun homeControlsAndCoreFlowsRespondToTouch() {
        composeRule.waitForIdle()
        // Subject card -> Chapter list -> Chapter detail -> Simulation Lab -> Flashcards
        composeRule.onNodeWithTag("subject_card_physics").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("chapter_card_phy_01").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("section_chip_formulas").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("launch_flashcards_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("flashcard_next_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("top_bar_back_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("top_bar_back_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("top_bar_back_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        // Home search bar & Settings
        composeRule.onNodeWithTag("home_search_bar").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("global_search_input").assertIsDisplayed()
        composeRule.onNodeWithTag("top_bar_back_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("home_settings_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("settings_font_scale_slider").assertIsDisplayed()
        composeRule.onNodeWithTag("top_bar_back_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        // Bottom navigation tabs & FAB
        composeRule.onNodeWithTag("nav_tab_subjects").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("nav_tab_revision").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("nav_tab_practice").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("nav_tab_progress").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("fab_ai_doubt_solver").assertIsDisplayed().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("ai_doubt_input").assertIsDisplayed()
    }
}
