package com.demoblaze.questions;

import com.demoblaze.pages.OrderForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Returns the confirmation message shown when the purchase is finished.
 */
public class TheConfirmationMessage implements Question<String> {

    public static TheConfirmationMessage displayed() {
        return new TheConfirmationMessage();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(OrderForm.CONFIRMATION_MESSAGE)
                .answeredBy(actor);
    }

    @Override
    public String toString() {
        return "the purchase confirmation message";
    }
}
