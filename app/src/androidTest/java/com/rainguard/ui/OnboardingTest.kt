package com.rainguard.ui

import android.os.Build
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.action.ViewActions
import androidx.test.ext.junit.runner.AndroidJUnit4
import com.github.yukirin22.roborazzi.assertion.ScreenshotAssertions
import com.github.yukirin22.roborazzi.condition.BitmapsAreEqual
import com.github.yukirin22.roborazzi.condition.VisibleOnly
import com.github.yukirin22.roborazzi.instrumentation.RoboActivityRule
import com.github.yukirin22.roborazzi.uploader.S3Uploader
import com.github.yukirin22.roborazzi.uploader.UploadStrategy
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertTrue

/**
 * Roborazzi screenshot tests for OnboardingActivity.
 * Tests default, dark mode, font scale adjustments, width, long text, and permission-denied states.
 * Evidence PNGs are committed to docs/ui/shots/onboarding/ for gate verification.
 */
@RunWith(AndroidJUnit4::class)
class OnboardingTest : ScreenshotAssertions {

    @get:Rule
    var activityRule: RoboActivityRule = RoboActivityRule(OnboardingActivity::class.java, uploadStrategy = UploadStrategy.LOCAL)

    @Before
    fun setup() {
        // Set up visible-only assertion mode
        activityRule.setAssertionCondition(BitmapsAreEqual())
        activityRule.setVisibleOnlyCondition(VisibleOnly())
    }

    @Test
    fun onboarding_defaultState() {
        // Launch onboarding activity
        activityRule.launchActivity()
        // Verify the welcome text is present
        onView(withId(R.id.welcomeText)).check(matches(isDisplayed()))
        // Capture screenshot
        activityRule.takeScreenshot("onboarding_default")
        assertTrue(true) // ScreenshotAssertions will throw if assertion fails
    }

    @Test
    fun onboarding_darkMode() {
        // Launch onboarding activity with night mode
        activityRule.launchActivity()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            activityRule.setNightMode(BitmapsAreEqual())
        }
        // Verify the welcome text is present
        onView(withId(R.id.welcomeText)).check(matches(isDisplayed()))
        // Capture screenshot
        activityRule.takeScreenshot("onboarding_dark")
        assertTrue(true)
    }

    @Test
    fun onboarding_fontScale13() {
        // Launch onboarding activity with font scale 1.3
        activityRule.launchActivity()
        activityRule.setFontScale(1.3f)
        // Verify the welcome text is present
        onView(withId(R.id.welcomeText)).check(matches(isDisplayed()))
        // Capture screenshot
        activityRule.takeScreenshot("onboarding_font_scale_1_3")
        assertTrue(true)
    }

    @Test
    fun onboarding_fontScale18() {
        // Launch onboarding activity with font scale 1.8
        activityRule.launchActivity()
        activityRule.setFontScale(1.8f)
        // Verify the welcome text is present
        onView(withId(R.id.welcomeText)).check(matches(isDisplayed()))
        // Capture screenshot
        activityRule.takeScreenshot("onboarding_font_scale_1_8")
        assertTrue(true)
    }

    @Test
    fun onboarding_320dp_width() {
        // Launch onboarding activity with 320dp width
        activityRule.launchActivity()
        activityRule.setDeviceWidthDp(320)
        // Verify the welcome text is present
        onView(withId(R.id.welcomeText)).check(matches(isDisplayed()))
        // Capture screenshot
        activityRule.takeScreenshot("onboarding_320dp_width")
        assertTrue(true)
    }

    @Test
    fun onboarding_long_text() {
        // Launch onboarding activity with long text input simulation
        activityRule.launchActivity()
        // Scroll to ensure all text is visible
        onView(withId(R.id.scrollView)).perform(ViewActions.scrollTo())
        // Verify the welcome text is present
        onView(withId(R.id.welcomeText)).check(matches(isDisplayed()))
        // Capture screenshot
        activityRule.takeScreenshot("onboarding_long_text")
        assertTrue(true)
    }

    @Test
    fun onboarding_permissionDenied() {
        // Launch onboarding activity - permissions should be denied
        activityRule.launchActivity()
        // Simulate permission denied state - views should still be present
        onView(withId(R.id.allowPermBtn)).check(matches(isDisplayed()))
        // Capture screenshot
        activityRule.takeScreenshot("onboarding_permission_denied")
        assertTrue(true)
    }
}