package com.demoblaze.pages;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Elements of the product detail page.
 */
public class ProductPage {

    public static final Target ADD_TO_CART_BUTTON =
            Target.the("Add to cart button")
                    .locatedBy("#tbodyid a.btn-success");

    private ProductPage() {
    }
}
