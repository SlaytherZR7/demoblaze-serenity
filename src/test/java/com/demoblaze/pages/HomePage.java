package com.demoblaze.pages;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Elements of the store home page.
 */
public class HomePage {

    public static final Target CART_LINK =
            Target.the("cart link")
                    .locatedBy("#cartur");

    private HomePage() {
    }

    /**
     * Product link with the given name.
     */
    public static Target product(String name) {
        return Target.the("the product " + name)
                .locatedBy("//div[@id='tbodyid']//a[normalize-space()='" + name + "']");
    }
}
