package com.example.lista

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test of view 05 (not needed at the exam): gradlew connectedDebugAndroidTest
@RunWith(AndroidJUnit4::class)
class WidokTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun dodanieNotatkiNaKoniecListy() {
        regula.scenario.onActivity { assertEquals(1, it.notatki.size) }
        onView(withId(R.id.poleTytul)).perform(replaceText("Urodziny"))
        onView(withId(R.id.poleTresc)).perform(replaceText("Urodziny Ali"))
        onView(withId(R.id.przyciskDodaj)).perform(click())
        onView(withText("Urodziny\nUrodziny Ali")).check(matches(isDisplayed()))
        regula.scenario.onActivity {
            assertEquals(2, it.notatki.size)
            assertFalse(it.notatki[1].wazna)
        }
    }
}
