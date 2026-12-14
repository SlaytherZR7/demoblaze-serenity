package com.demoblaze.tasks;

import com.demoblaze.configuration.TestConfiguration;
import com.demoblaze.interactions.AcceptTheAlert;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Opens the product detail page, adds the product to the cart, accepts the
 * confirmation alert and goes back to the home page.
 */
public class AddToCart implements Task {

    private final String product;

    public AddToCart(String product) {
        this.product = product;
    }

    public static AddToCart theProduct(String product) {
        return instrumented(AddToCart.class, product);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePage.product(product)),
                Click.on(ProductPage.ADD_TO_CART_BUTTON),
                AcceptTheAlert.now(),
                Open.url(TestConfiguration.STORE_URL)
        );
    }

    @Override
    public String toString() {
        return "adds the product '" + product + "' to the cart";
    }
}
