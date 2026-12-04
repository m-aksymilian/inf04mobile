package com.example.formularz

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test of view 01 (not needed at the exam): gradlew connectedDebugAndroidTest
@RunWith(AndroidJUnit4::class)
class WidokTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun walidacjaFormularza() {
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Autor: 00000000000")))
        onView(withId(R.id.poleEmail)).perform(typeText("janexample.com"), closeSoftKeyboard())
        onView(withId(R.id.przyciskZatwierdz)).perform(click())
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Nieprawidłowy adres e-mail")))
        onView(withId(R.id.poleEmail)).perform(replaceText("jan@example.com"))
        onView(withId(R.id.poleHaslo)).perform(replaceText("abc"))
        onView(withId(R.id.polePowtorzHaslo)).perform(replaceText("abd"))
        onView(withId(R.id.przyciskZatwierdz)).perform(click())
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Hasła się różnią")))
        onView(withId(R.id.polePowtorzHaslo)).perform(replaceText("abc"))
        onView(withId(R.id.przyciskZatwierdz)).perform(click())
        onView(withId(R.id.napisKomunikat)).check(matches(withText("Witaj jan@example.com")))
    }

    @Test
    fun numerIPrzelacznik() {
        onView(withId(R.id.poleNumer)).perform(replaceText("13"))
        onView(withId(R.id.przyciskNumer)).perform(click())
        onView(withId(R.id.napisNumer)).check(matches(withText("Numer prania: nie podano")))
        onView(withId(R.id.poleNumer)).perform(replaceText("12"))
        onView(withId(R.id.przyciskNumer)).perform(click())
        onView(withId(R.id.napisNumer)).check(matches(withText("Numer prania: 12")))
        onView(withId(R.id.przyciskWlacz)).perform(click())
        onView(withId(R.id.przyciskWlacz)).check(matches(withText("Wyłącz")))
        onView(withId(R.id.napisStan)).check(matches(withText("Odkurzacz włączony")))
        onView(withId(R.id.przyciskWlacz)).perform(click())
        onView(withId(R.id.przyciskWlacz)).check(matches(withText("Włącz")))
        onView(withId(R.id.napisStan)).check(matches(withText("Odkurzacz wyłączony")))
    }
}
