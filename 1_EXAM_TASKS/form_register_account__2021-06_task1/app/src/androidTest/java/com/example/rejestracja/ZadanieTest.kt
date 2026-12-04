package com.example.rejestracja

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

    private fun wpisz(email: String, haslo: String, powtorzone: String) {
        onView(withId(R.id.poleEmail)).perform(replaceText(email))
        onView(withId(R.id.poleHaslo)).perform(replaceText(haslo))
        onView(withId(R.id.polePowtorzHaslo)).perform(replaceText(powtorzone), closeSoftKeyboard())
        onView(withId(R.id.przyciskZatwierdz)).perform(click())
    }

    @Test
    fun stanPoczatkowy() {
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Autor: 00000000000")))
    }

    @Test
    fun komunikaty() {
        wpisz("ewa.poczta.pl", "abc", "abc")
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Nieprawidłowy adres e-mail")))
        wpisz("ewa@poczta.pl", "abc", "abd")
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Hasła się różnią")))
        wpisz("ewa@poczta.pl", "abc", "abc")
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Witaj ewa@poczta.pl")))
    }
}
