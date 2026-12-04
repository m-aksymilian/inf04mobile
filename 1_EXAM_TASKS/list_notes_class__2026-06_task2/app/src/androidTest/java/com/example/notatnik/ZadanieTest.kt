package com.example.notatnik

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test (not needed at the exam): checks what the grading key checks
@RunWith(AndroidJUnit4::class)
class ZadanieTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun jednaNotatkaIDodanie() {
        regula.scenario.onActivity { assertEquals(1, it.adapter.count) }
        onView(withId(R.id.poleTytul)).perform(replaceText("zakupy"))
        onView(withId(R.id.poleTresc)).perform(replaceText("mleko, chleb"), closeSoftKeyboard())
        onView(withId(R.id.przyciskDodaj)).perform(click())
        regula.scenario.onActivity {
            assertEquals(2, it.adapter.count)
            val dodana = it.notatki[1]
            assertEquals("zakupy", dodana.tytul)
            assertEquals("mleko, chleb", dodana.tresc)
            assertFalse(dodana.wazna)
            assertEquals("zakupy\nmleko, chleb", it.adapter.getItem(1).toString())
        }
    }
}
