package com.example.rzutkosci

import android.widget.ImageView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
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
    fun stanPoczatkowy() {
        onView(withId(R.id.napisSuma)).check(matches(withText("0")))
        onView(withId(R.id.przyciskRzut)).check(matches(withText("RZUT")))
    }

    @Test
    fun zablokowanaKoscNieZmieniaWartosci() {
        onView(withId(R.id.przyciskRzut)).perform(click())
        var przedBlokada = 0
        regula.scenario.onActivity { przedBlokada = it.kosci[0].liczbaOczek }
        onView(withId(R.id.obrazKosc1)).perform(click())
        regula.scenario.onActivity {
            assertEquals(0.5f, it.findViewById<ImageView>(R.id.obrazKosc1).alpha)
        }
        for (i in 1..10) {
            onView(withId(R.id.przyciskRzut)).perform(click())
        }
        regula.scenario.onActivity {
            assertEquals(przedBlokada, it.kosci[0].liczbaOczek)
            var suma = 0
            for (kosc in it.kosci) {
                assertTrue(kosc.liczbaOczek in 1..6)
                suma += kosc.liczbaOczek
            }
            assertEquals(suma.toString(), it.napisSuma.text.toString())
        }
        onView(withId(R.id.obrazKosc1)).perform(click())
        regula.scenario.onActivity {
            assertEquals(1.0f, it.findViewById<ImageView>(R.id.obrazKosc1).alpha)
        }
    }
}
