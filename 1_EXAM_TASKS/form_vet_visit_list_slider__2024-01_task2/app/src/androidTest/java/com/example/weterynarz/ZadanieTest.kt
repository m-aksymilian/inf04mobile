package com.example.weterynarz

import android.widget.ListView
import android.widget.SeekBar
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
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

// self-test (not needed at the exam): checks what the grading key checks
@RunWith(AndroidJUnit4::class)
class ZadanieTest {
    @get:Rule
    val regula = ActivityScenarioRule(MainActivity::class.java)

    private fun kliknijGatunek(numer: Int) {
        onData(anything()).inAdapterView(withId(R.id.listaGatunkow)).atPosition(numer).perform(click())
    }

    @Test
    fun listaZmieniaMaksimumSuwaka() {
        regula.scenario.onActivity {
            assertEquals(3, it.findViewById<ListView>(R.id.listaGatunkow).adapter.count)
            assertEquals(20, it.findViewById<SeekBar>(R.id.suwakWiek).max)
        }
        kliknijGatunek(0)
        regula.scenario.onActivity { assertEquals(18, it.findViewById<SeekBar>(R.id.suwakWiek).max) }
        kliknijGatunek(2)
        regula.scenario.onActivity { assertEquals(9, it.findViewById<SeekBar>(R.id.suwakWiek).max) }
        kliknijGatunek(1)
        regula.scenario.onActivity { assertEquals(20, it.findViewById<SeekBar>(R.id.suwakWiek).max) }
    }

    @Test
    fun podsumowanieZPrzecinkami() {
        kliknijGatunek(1)
        regula.scenario.onActivity { it.findViewById<SeekBar>(R.id.suwakWiek).progress = 5 }
        onView(withId(R.id.napisWiek)).check(matches(withText("5")))
        onView(withId(R.id.poleWlasciciel)).perform(replaceText("Jan Kowalski"))
        onView(withId(R.id.poleCel)).perform(replaceText("szczepienie"), closeSoftKeyboard())
        onView(withId(R.id.przyciskOk)).perform(click())
        onView(withId(R.id.napisPodsumowanie)).check(matches(withText("Jan Kowalski, Kot, 5, szczepienie, 16:00")))
    }
}
