package com.example.quiz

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

// self-test (not needed at the exam): checks what the grading key checks
@RunWith(AndroidJUnit4::class)
class ZadanieTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun calyQuizIPowrotDoPierwszego() {
        onView(withId(R.id.napisPytanie)).check(matches(withText("Które to schronisko?")))
        onView(withId(R.id.odpowiedzB)).perform(click())
        onView(withId(R.id.przyciskDalej)).perform(click())

        onView(withId(R.id.napisPytanie)).check(matches(withText("Zwierzę na zdjęciu to")))
        onView(withId(R.id.odpowiedzA)).check(matches(isNotChecked()))
        onView(withId(R.id.odpowiedzB)).check(matches(isNotChecked()))
        onView(withId(R.id.odpowiedzC)).check(matches(isNotChecked()))
        onView(withId(R.id.odpowiedzC)).perform(click())
        onView(withId(R.id.przyciskDalej)).perform(click())

        onView(withId(R.id.napisPytanie)).check(matches(withText("W oddali są widoczne")))
        onView(withId(R.id.odpowiedzC)).perform(click())
        onView(withId(R.id.przyciskDalej)).perform(click())

        onView(withId(R.id.napisPytanie)).check(matches(withText("Które to schronisko?")))
        regula.scenario.onActivity { assertEquals(2, it.punkty) }
    }
}
