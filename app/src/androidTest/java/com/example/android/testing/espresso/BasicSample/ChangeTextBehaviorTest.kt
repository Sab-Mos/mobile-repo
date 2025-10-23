@file:Suppress("PackageName")
package com.example.android.testing.espresso.BasicSample

import androidx.test.espresso.Espresso
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ChangeTextBehaviorTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun typeFood_changeText_showsFoodAbove() {
        val food = "Khinkali"

        Espresso.onView(ViewMatchers.withId(R.id.editTextUserInput))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
            .perform(ViewActions.replaceText(food), ViewActions.closeSoftKeyboard())

        Espresso.onView(ViewMatchers.withId(R.id.changeTextBt))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
            .perform(ViewActions.click())

        Espresso.onView(ViewMatchers.withId(R.id.textToBeChanged))
            .check(ViewAssertions.matches(ViewMatchers.withText(food)))
    }

    @Test
    fun typeMovie_change_thenOpenActivity_andVerify() {
        val firstMovie = "Interstellar"
        val secondMovie = "Dune"

        Espresso.onView(ViewMatchers.withId(R.id.editTextUserInput))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
            .perform(ViewActions.replaceText(firstMovie), ViewActions.closeSoftKeyboard())

        Espresso.onView(ViewMatchers.withId(R.id.changeTextBt))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
            .perform(ViewActions.click())

        Espresso.onView(ViewMatchers.withId(R.id.textToBeChanged))
            .check(ViewAssertions.matches(ViewMatchers.withText(firstMovie)))

        Espresso.onView(ViewMatchers.withId(R.id.editTextUserInput))
            .perform(ViewActions.replaceText(secondMovie), ViewActions.closeSoftKeyboard())

        Espresso.onView(ViewMatchers.withId(R.id.activityChangeTextBtn))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
            .perform(ViewActions.click())

        Espresso.onView(ViewMatchers.withId(R.id.show_text_view))
            .check(ViewAssertions.matches(ViewMatchers.withText(secondMovie)))
    }
}