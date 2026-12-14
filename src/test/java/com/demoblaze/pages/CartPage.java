package com.demoblaze.pages;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Elements of the shopping cart page.
 */
public class CartPage {

    public static final Target PRODUCT_NAMES =
            Target.the("product names in the cart")
                    .locatedBy("#tbodyid tr td:nth-child(2)");

    public static final Target PLACE_ORDER_BUTTON =
            Target.the("Place Order button")
                    .locatedBy("//button[@data-target='#orderModal']");

    private CartPage() {
    }
}
