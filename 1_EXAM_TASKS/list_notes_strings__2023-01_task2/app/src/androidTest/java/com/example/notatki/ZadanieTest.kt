package com.example.notatki

import android.widget.ListView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.matcher.ViewMatchers.withId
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
    fun trzyNotatkiIDodanie() {
        regula.scenario.onActivity {
            val lista = it.findViewById<ListView>(R.id.listaNotatek)
            assertEquals(3, lista.adapter.count)
            assertEquals("Zakupy: chleb, masło, ser", lista.adapter.getItem(0))
        }
        onView(withId(R.id.poleNotatka)).perform(replaceText("Urodziny Ali"), closeSoftKeyboard())
        onView(withId(R.id.przyciskDodaj)).perform(click())
        regula.scenario.onActivity {
            val lista = it.findViewById<ListView>(R.id.listaNotatek)
            assertEquals(4, lista.adapter.count)
            assertEquals("Urodziny Ali", lista.adapter.getItem(3))
        }
    }
}
