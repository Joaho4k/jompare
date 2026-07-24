package com.example.jompare

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginUITest {

    @get:Rule
    val activityRule =
        ActivityScenarioRule(LoginActivity::class.java)

    @Test
    fun loginConCamposVacios_muestraErrorEnCorreo() {

        // ARRANGE: dejar los dos campos vacíos
        onView(withId(R.id.etEmail))
            .perform(replaceText(""))

        onView(withId(R.id.etPassword))
            .perform(replaceText(""))

        // ACT: presionar el botón de inicio de sesión
        onView(withId(R.id.btnLogin))
            .perform(click())

        // ASSERT: comprobar que aparece el mensaje de error
        onView(withText("Ingrese el correo"))
            .check(matches(isDisplayed()))
    }
}