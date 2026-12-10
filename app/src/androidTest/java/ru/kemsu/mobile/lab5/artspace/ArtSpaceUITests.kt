package ru.kemsu.mobile.lab5.artspace

import android.content.pm.ActivityInfo
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class ArtSpaceUITests {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun nextAndPreviousCycleThroughRealPictures() {
        rule.onNodeWithTag("title").assertTextEquals("Sunset on the beach")
        rule.onNodeWithTag("next").performClick()
        rule.onNodeWithTag("title").assertTextEquals("A quiet lake")
        rule.onNodeWithContentDescription("A quiet lake").assertExists()
        rule.onNodeWithTag("next").performClick()
        rule.onNodeWithTag("title").assertTextEquals("Dawn over the water")
        rule.onNodeWithTag("next").performClick()
        rule.onNodeWithTag("position").assertTextEquals("1 / 3")
        rule.onNodeWithTag("previous").performClick()
        rule.onNodeWithTag("position").assertTextEquals("3 / 3")
    }
    @Test fun selectedPictureSurvivesActivityRecreation() {
        rule.onNodeWithTag("next").performClick()
        rule.activityRule.scenario.recreate()
        rule.onNodeWithTag("title").assertTextEquals("A quiet lake")
        rule.onNodeWithTag("position").assertTextEquals("2 / 3")
    }
    @Test fun landscapeKeepsPictureAndNavigationVisible() {
        try {
            rule.activityRule.scenario.onActivity {
                it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
            }
            rule.waitUntil(10000) {
                rule.activity.resources.configuration.orientation ==
                    android.content.res.Configuration.ORIENTATION_LANDSCAPE
            }
            rule.onNodeWithTag("artwork").assertIsDisplayed()
            rule.onNodeWithTag("next").assertIsDisplayed().performClick()
            rule.onNodeWithTag("title").assertTextEquals("A quiet lake")
            rule.onNodeWithTag("previous").assertIsDisplayed()
        } finally {
            rule.activityRule.scenario.onActivity {
                it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
            }
        }
    }
}

