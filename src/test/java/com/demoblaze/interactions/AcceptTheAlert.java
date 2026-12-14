package com.demoblaze.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Accepts the native alert shown by DemoBlaze (for example "Product added")
 * after adding a product to the cart.
 */
public class AcceptTheAlert implements Interaction {

    private static final Duration MAX_WAIT = Duration.ofSeconds(20);

    public static AcceptTheAlert now() {
        return new AcceptTheAlert();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriverWait wait = new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), MAX_WAIT);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }
}
