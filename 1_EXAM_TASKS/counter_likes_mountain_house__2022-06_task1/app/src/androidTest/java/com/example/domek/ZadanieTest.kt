package com.example.domek

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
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

    @Test
    fun licznikPolubien() {
        onView(withId(R.id.napisPolubienia)).check(matches(withText("0 polubień")))
        onView(withId(R.id.przyciskUsun)).perform(click())
        onView(withId(R.id.napisPolubienia)).check(matches(withText("0 polubień")))
        for (i in 1..5) {
            onView(withId(R.id.przyciskPolub)).perform(click())
        }
        onView(withId(R.id.napisPolubienia)).check(matches(withText("5 polubień")))
        onView(withId(R.id.przyciskUsun)).perform(click())
        onView(withId(R.id.napisPolubienia)).check(matches(withText("4 polubień")))
    }
}
