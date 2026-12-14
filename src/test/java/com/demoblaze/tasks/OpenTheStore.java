package com.demoblaze.tasks;

import com.demoblaze.configuration.TestConfiguration;
import com.demoblaze.interactions.ClearTheCookies;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

/**
 * Opens the DemoBlaze store with an empty cart.
 */
public class OpenTheStore implements Task {

    public static OpenTheStore thePage() {
        return new OpenTheStore();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(TestConfiguration.STORE_URL),
                ClearTheCookies.fromTheBrowser(),
                Open.url(TestConfiguration.STORE_URL)
        );
    }

    @Override
    public String toString() {
        return "opens the DemoBlaze store";
    }
}
