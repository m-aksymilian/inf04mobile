package com.example.suwakwybor

import android.util.TypedValue
import android.widget.SeekBar
import android.widget.TextView
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.anything
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

// self-test of view 03 (not needed at the exam): gradlew connectedDebugAndroidTest
@RunWith(AndroidJUnit4::class)
class WidokTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun gatunekZmieniaMaksimumIPodsumowanie() {
        onView(withId(R.id.poleWlasciciel)).perform(replaceText("Jan Kowalski"))
        onData(anything()).inAdapterView(withId(R.id.listaGatunkow)).atPosition(2).perform(click())
        regula.scenario.onActivity {
            val suwak = it.findViewById<SeekBar>(R.id.suwakWiek)
            assertEquals(9, suwak.max)
            suwak.progress = 5
        }
        onView(withId(R.id.napisWiek)).check(matches(withText("5")))
        onView(withId(R.id.poleCel)).perform(replaceText("szczepienie"))
        onView(withId(R.id.przyciskOk)).perform(click())
        onView(withId(R.id.napisPodsumowanie))
            .check(matches(withText("Jan Kowalski, Świnka morska, 5, szczepienie, 16:00")))
    }

    @Test
    fun rozmiarIKaruzela() {
        regula.scenario.onActivity { it.findViewById<SeekBar>(R.id.suwakRozmiar).progress = 30 }
        onView(withId(R.id.napisRozmiar)).check(matches(withText("Rozmiar: 30")))
        regula.scenario.onActivity {
            val cytat = it.findViewById<TextView>(R.id.napisCytat)
            val oczekiwane = TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_SP, 30f, it.resources.displayMetrics
            )
            assertEquals(oczekiwane, cytat.textSize, 0.5f)
        }
        onView(withId(R.id.przyciskNastepny)).perform(click())
        onView(withId(R.id.napisCytat)).check(matches(withText("Good morning")))
        onView(withId(R.id.przyciskNastepny)).perform(click(), click())
        onView(withId(R.id.napisCytat)).check(matches(withText("Dzień dobry")))
    }
}
