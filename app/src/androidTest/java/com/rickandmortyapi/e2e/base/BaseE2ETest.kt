package com.rickandmortyapi.e2e.base

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.rickandmortyapi.ui.activity.MainActivity
import org.junit.After
import org.junit.Before
import org.junit.Rule

abstract class BaseE2ETest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val animationDisabler = SystemAnimationsDisabler()

    @Before
    fun setup() {
        animationDisabler.disable()
        composeTestRule.waitForIdle()
    }

    @After
    fun tearDown() {
        animationDisabler.enable()
    }
}
