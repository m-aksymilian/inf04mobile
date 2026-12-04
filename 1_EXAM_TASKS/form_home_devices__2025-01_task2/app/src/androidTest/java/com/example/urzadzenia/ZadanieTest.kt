package com.example.urzadzenia

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test (not needed at the exam): checks what the grading key checks
@RunWith(AndroidJUnit4::class)
class ZadanieTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    private fun zatwierdz(tekst: String) {
        onView(withId(R.id.poleNumerPrania)).perform(replaceText(tekst), closeSoftKeyboard())
        onView(withId(R.id.przyciskZatwierdz)).perform(click())
    }

    @Test
    fun numerPraniaTylko1do12() {
        onView(withId(R.id.napisNumerPrania)).check(matches(withText("Numer prania: nie podano")))
        zatwierdz("13")
        onView(withId(R.id.napisNumerPrania)).check(matches(withText("Numer prania: nie podano")))
        zatwierdz("")
        onView(withId(R.id.napisNumerPrania)).check(matches(withText("Numer prania: nie podano")))
        zatwierdz("12")
        onView(withId(R.id.napisNumerPrania)).check(matches(withText("Numer prania: 12")))
        zatwierdz("0")
        onView(withId(R.id.napisNumerPrania)).check(matches(withText("Numer prania: 12")))
    }

    @Test
    fun wlaczWylacz() {
        onView(withId(R.id.przyciskOdkurzacz)).perform(click())
        onView(withId(R.id.przyciskOdkurzacz)).check(matches(withText("Wyłącz")))
        onView(withId(R.id.napisOdkurzacz)).check(matches(withText("Odkurzacz włączony")))
        onView(withId(R.id.przyciskOdkurzacz)).perform(click())
        onView(withId(R.id.przyciskOdkurzacz)).check(matches(withText("Włącz")))
        onView(withId(R.id.napisOdkurzacz)).check(matches(withText("Odkurzacz wyłączony")))
    }
}
