package com.e1rm.calculator

import android.os.Looper
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

/** The RPE dropdown uses the Material3 menuAnchor(type) API. */
@RunWith(AndroidJUnit4::class)
class RpeDropdownTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun rpeDropdown_opensAndSelectsAValue() {
        var rpe by mutableStateOf(10.0)
        compose.setContent {
            E1RMCalculatorTheme {
                OneRepMaxScreen(selectedRpe = rpe, onRpeChanged = { rpe = it })
            }
        }

        compose.onNodeWithText("RPE: 10.0").performClick()
        compose.onNodeWithText("RPE 8.5").performClick()

        assertEquals(8.5, rpe, 0.0)
        compose.onNodeWithText("RPE: 8.5").assertExists()
    }
}

/** No orientation lock: rotating must keep what the user typed. */
@RunWith(AndroidJUnit4::class)
@Config(qualifiers = "w411dp-h891dp-port")
class RotationTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    @Test
    fun rotation_keepsTheEnteredWeight() {
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        val before = controller.get()
        compose.onNodeWithText("Weight (kg)").performTextInput("142.5")
        compose.onNodeWithText("142.5").assertExists()

        RuntimeEnvironment.setQualifiers("w891dp-h411dp-land")
        controller.configurationChange()
        shadowOf(Looper.getMainLooper()).idle()

        assertSame("The activity must not be recreated", before, controller.get())
        compose.onNodeWithText("142.5").assertExists()
    }
}
