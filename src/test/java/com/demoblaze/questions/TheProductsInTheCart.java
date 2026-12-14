package com.demoblaze.questions;

import com.demoblaze.pages.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;

/**
 * Returns the names of the products displayed in the cart.
 */
public class TheProductsInTheCart implements Question<List<String>> {

    public static TheProductsInTheCart displayed() {
        return new TheProductsInTheCart();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        return List.copyOf(Text.ofEach(CartPage.PRODUCT_NAMES)
                .answeredBy(actor));
    }

    @Override
    public String toString() {
        return "the products in the cart";
    }
}
