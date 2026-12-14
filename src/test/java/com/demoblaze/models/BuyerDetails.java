package com.demoblaze.models;

/**
 * Data that the customer enters in the purchase form.
 */
public record BuyerDetails(
        String name,
        String country,
        String city,
        String card,
        String month,
        String year) {

    /**
     * Test data used by the scenario.
     */
    public static BuyerDetails defaults() {
        return new BuyerDetails(
                "Juan Perez",
                "Mexico",
                "Ciudad de Mexico",
                "4111111111111111",
                "12",
                "2026");
    }
}
