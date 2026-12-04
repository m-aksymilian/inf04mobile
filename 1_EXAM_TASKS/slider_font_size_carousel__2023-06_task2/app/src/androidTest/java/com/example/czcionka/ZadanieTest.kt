package com.example.czcionka

import android.util.TypedValue
import android.widget.SeekBar
import android.widget.TextView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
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
    fun suwakZmieniaRozmiar() {
        regula.scenario.onActivity {
            val suwak = it.findViewById<SeekBar>(R.id.suwakRozmiar)
            assertEquals(40, suwak.max)
            suwak.progress = 30
            val cytat = it.findViewById<TextView>(R.id.napisCytat)
            val oczekiwane = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 30f, it.resources.displayMetrics)
            assertEquals(oczekiwane, cytat.textSize, 0.5f)
        }
        onView(withId(R.id.napisRozmiar)).check(matches(withText("Rozmiar: 30")))
    }

    @Test
    fun karuzelaCytatow() {
        onView(withId(R.id.napisCytat)).check(matches(withText("Dzień dobry")))
        onView(withId(R.id.przyciskDalej)).perform(click())
        onView(withId(R.id.napisCytat)).check(matches(withText("Good morning")))
        onView(withId(R.id.przyciskDalej)).perform(click())
        onView(withId(R.id.napisCytat)).check(matches(withText("Buenos dias")))
        onView(withId(R.id.przyciskDalej)).perform(click())
        onView(withId(R.id.napisCytat)).check(matches(withText("Dzień dobry")))
    }
}
