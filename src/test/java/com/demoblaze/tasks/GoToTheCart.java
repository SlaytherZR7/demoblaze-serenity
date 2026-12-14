package com.demoblaze.tasks;

import com.demoblaze.interactions.ClickUsingJavaScript;
import com.demoblaze.pages.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

/**
 * Navigates to the cart page from the top menu.
 */
public class GoToTheCart implements Task {

    public static GoToTheCart fromTheStore() {
        return new GoToTheCart();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ClickUsingJavaScript.on(HomePage.CART_LINK));
    }

    @Override
    public String toString() {
        return "reviews the shopping cart";
    }
}
