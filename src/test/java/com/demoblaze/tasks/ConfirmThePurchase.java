package com.demoblaze.tasks;

import com.demoblaze.pages.OrderForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Presses "Purchase" and waits for the purchase confirmation message.
 */
public class ConfirmThePurchase implements Task {

    public static ConfirmThePurchase ofTheOrder() {
        return new ConfirmThePurchase();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(OrderForm.PURCHASE_BUTTON),
                WaitUntil.the(OrderForm.CONFIRMATION_MESSAGE, isVisible())
                        .forNoMoreThan(20).seconds()
        );
    }

    @Override
    public String toString() {
        return "confirms the purchase of the order";
    }
}
