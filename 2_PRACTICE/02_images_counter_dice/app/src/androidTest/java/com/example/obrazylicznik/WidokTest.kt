package com.example.obrazylicznik

import android.widget.ImageView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.startsWith
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test of view 02 (not needed at the exam): gradlew connectedDebugAndroidTest
@RunWith(AndroidJUnit4::class)
class WidokTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun licznikNieSchodziPonizejZera() {
        onView(withId(R.id.przyciskUsun)).perform(click())
        onView(withId(R.id.napisPolubienia)).check(matches(withText("0 polubień")))
        onView(withId(R.id.przyciskPolub)).perform(click(), click(), click())
        onView(withId(R.id.przyciskUsun)).perform(click())
        onView(withId(R.id.napisPolubienia)).check(matches(withText("2 polubień")))
    }

    @Test
    fun rzutBlokadaIReset() {
        onView(withId(R.id.obrazKosc1)).perform(scrollTo(), click())
        regula.scenario.onActivity { assertEquals(0.5f, it.findViewById<ImageView>(R.id.obrazKosc1).alpha) }
        onView(withId(R.id.przyciskRzut)).perform(scrollTo(), click())
        onView(withId(R.id.napisWynikGry)).check(matches(withText(startsWith("Wynik gry: "))))
        onView(withId(R.id.przyciskReset)).perform(scrollTo(), click())
        onView(withId(R.id.napisWynikRzutu)).check(matches(withText("Wynik tego losowania: 0")))
        onView(withId(R.id.napisWynikGry)).check(matches(withText("Wynik gry: 0")))
        regula.scenario.onActivity { assertEquals(1.0f, it.findViewById<ImageView>(R.id.obrazKosc1).alpha) }
    }
}
