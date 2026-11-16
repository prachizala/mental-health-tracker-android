package com.mentalhealth.tracker;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

/**
 * Instrumented UI test for MainActivity using Espresso.
 * Tests activity launch, dashboard element rendering, and navigation triggers.
 */
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testActivityLaunchDisplaysDashboardHeaders() {
        // Verify greeting and date header are visible on launch
        onView(withId(R.id.tvGreeting)).check(matches(isDisplayed()));
        onView(withId(R.id.tvDate)).check(matches(isDisplayed()));

        // Verify streak counter and current mood cards
        onView(withId(R.id.tvStreak)).check(matches(isDisplayed()));
        onView(withId(R.id.tvCurrentMood)).check(matches(isDisplayed()));
    }

    @Test
    public void testNavigationCardsAreDisplayed() {
        // Verify all 4 action cards exist and are rendered on the screen
        onView(withId(R.id.cardRelax)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.cardBreath)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.cardJournal)).perform(scrollTo()).check(matches(isDisplayed()));
        onView(withId(R.id.cardHistory)).perform(scrollTo()).check(matches(isDisplayed()));
    }

    @Test
    public void testNavigationToRelaxActivity() {
        // Click on Relax Card and verify navigation succeeds without crash
        onView(withId(R.id.cardRelax)).perform(scrollTo(), click());
        // Verify back navigation returns to MainActivity
        Espresso.pressBack();
        onView(withId(R.id.tvGreeting)).check(matches(isDisplayed()));
    }

    @Test
    public void testNavigationToJournalActivity() {
        // Click on Journal Card and verify navigation succeeds without crash
        onView(withId(R.id.cardJournal)).perform(scrollTo(), click());
        Espresso.pressBack();
        onView(withId(R.id.tvGreeting)).check(matches(isDisplayed()));
    }
}
