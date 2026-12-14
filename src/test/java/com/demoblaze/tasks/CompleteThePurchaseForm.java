package com.demoblaze.tasks;

import com.demoblaze.models.BuyerDetails;
import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.OrderForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Opens the "Place Order" window and fills in every field.
 */
public class CompleteThePurchaseForm implements Task {

    private final BuyerDetails details;

    public CompleteThePurchaseForm(BuyerDetails details) {
        this.details = details;
    }

    public static CompleteThePurchaseForm withTheDetails(BuyerDetails details) {
        return instrumented(CompleteThePurchaseForm.class, details);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.PLACE_ORDER_BUTTON),
                WaitUntil.the(OrderForm.NAME_FIELD, isVisible()).forNoMoreThan(20).seconds(),
                Enter.theValue(details.name()).into(OrderForm.NAME_FIELD),
                Enter.theValue(details.country()).into(OrderForm.COUNTRY_FIELD),
                Enter.theValue(details.city()).into(OrderForm.CITY_FIELD),
                Enter.theValue(details.card()).into(OrderForm.CARD_FIELD),
                Enter.theValue(details.month()).into(OrderForm.MONTH_FIELD),
                Enter.theValue(details.year()).into(OrderForm.YEAR_FIELD)
        );
    }

    @Override
    public String toString() {
        return "completes the purchase form with the customer details";
    }
}
