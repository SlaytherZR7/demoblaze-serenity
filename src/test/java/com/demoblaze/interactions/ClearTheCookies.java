package com.demoblaze.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

/**
 * Deletes the browser cookies. DemoBlaze identifies the cart with a cookie,
 * so clearing it guarantees that every scenario starts with an empty cart.
 */
public class ClearTheCookies implements Interaction {

    public static ClearTheCookies fromTheBrowser() {
        return new ClearTheCookies();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        BrowseTheWeb.as(actor).getDriver().manage().deleteAllCookies();
    }
}
