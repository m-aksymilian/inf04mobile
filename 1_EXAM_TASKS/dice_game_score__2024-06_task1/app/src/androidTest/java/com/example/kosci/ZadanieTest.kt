package com.example.kosci

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.startsWith
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test (not needed at the exam): checks what the grading key checks
@RunWith(AndroidJUnit4::class)
class ZadanieTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun punktyZaPowtorzenia() {
        regula.scenario.onActivity {
            assertEquals(10, it.policzPunkty(intArrayOf(5, 5, 1, 2, 3)))
            assertEquals(0, it.policzPunkty(intArrayOf(1, 2, 3, 4, 5)))
            assertEquals(30, it.policzPunkty(intArrayOf(6, 6, 6, 6, 6)))
            assertEquals(8, it.policzPunkty(intArrayOf(1, 1, 3, 3, 4)))
        }
    }

    @Test
    fun rzutIReset() {
        onView(withId(R.id.przyciskRzuc)).perform(click())
        onView(withId(R.id.napisWynikLosowania)).check(matches(withText(startsWith("Wynik tego losowania: "))))
        regula.scenario.onActivity {
            for (liczba in it.wylosowaneLiczby) {
                assertTrue(liczba in 1..6)
            }
        }
        onView(withId(R.id.przyciskResetuj)).perform(click())
        onView(withId(R.id.napisWynikLosowania)).check(matches(withText("Wynik tego losowania: 0")))
        onView(withId(R.id.napisWynikGry)).check(matches(withText("Wynik gry: 0")))
    }
}
