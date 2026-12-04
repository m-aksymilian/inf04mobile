package com.example.quizradio

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isNotChecked
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test of view 04 (not needed at the exam): gradlew connectedDebugAndroidTest
@RunWith(AndroidJUnit4::class)
class WidokTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun punktyKolejnePytanieIPowrot() {
        onView(withId(R.id.napisPytanie)).check(matches(withText("Które to schronisko?")))
        onView(withId(R.id.odpowiedzB)).perform(click())          // correct
        onView(withId(R.id.przyciskDalej)).perform(click())
        onView(withId(R.id.napisPytanie)).check(matches(withText("Zwierzę na zdjęciu to")))
        onView(withId(R.id.odpowiedzA)).check(matches(isNotChecked()))
        onView(withId(R.id.odpowiedzB)).check(matches(isNotChecked()))
        onView(withId(R.id.odpowiedzC)).check(matches(isNotChecked()))
        onView(withId(R.id.odpowiedzC)).perform(click())          // wrong
        onView(withId(R.id.przyciskDalej)).perform(click())
        onView(withId(R.id.przyciskDalej)).perform(click())       // last -> first
        onView(withId(R.id.napisPytanie)).check(matches(withText("Które to schronisko?")))
        regula.scenario.onActivity { assertEquals(1, it.punkty) }
    }
}
