package com.demoblaze.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

/**
 * Clicks an element using JavaScript.
 *
 * DemoBlaze's carousel can overlap the top navigation bar, so a regular click
 * on the "Cart" link sometimes fails with "element click intercepted".
 */
public class ClickUsingJavaScript implements Interaction {

    private final Target target;

    private ClickUsingJavaScript(Target target) {
        this.target = target;
    }

    public static ClickUsingJavaScript on(Target target) {
        return new ClickUsingJavaScript(target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebElement element = target.resolveFor(actor);
        JavascriptExecutor javascriptExecutor =
                (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        javascriptExecutor.executeScript("arguments[0].click();", element);
    }
}
