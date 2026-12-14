package com.demoblaze.pages;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Elements of the purchase form (modal window) and its confirmation.
 */
public class OrderForm {

    public static final Target NAME_FIELD =
            Target.the("name field")
                    .locatedBy("#name");

    public static final Target COUNTRY_FIELD =
            Target.the("country field")
                    .locatedBy("#country");

    public static final Target CITY_FIELD =
            Target.the("city field")
                    .locatedBy("#city");

    public static final Target CARD_FIELD =
            Target.the("credit card field")
                    .locatedBy("#card");

    public static final Target MONTH_FIELD =
            Target.the("month field")
                    .locatedBy("#month");

    public static final Target YEAR_FIELD =
            Target.the("year field")
                    .locatedBy("#year");

    public static final Target PURCHASE_BUTTON =
            Target.the("Purchase button")
                    .locatedBy("//div[@id='orderModal']//button[@onclick='purchaseOrder()']");

    public static final Target CONFIRMATION_MESSAGE =
            Target.the("purchase confirmation message")
                    .locatedBy(".sweet-alert h2");

    private OrderForm() {
    }
}
