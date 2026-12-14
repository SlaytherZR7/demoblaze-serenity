package com.demoblaze.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

/**
 * Prepares the scenario: sets up the stage with the actors and, at the end,
 * closes the browser.
 */
public class ScenarioSetup {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void tearDown() {
        OnStage.drawTheCurtain();
    }
}
