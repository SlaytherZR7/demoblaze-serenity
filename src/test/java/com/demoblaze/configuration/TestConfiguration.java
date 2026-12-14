package com.demoblaze.configuration;

/**
 * General configuration values for the tests.
 */
public final class TestConfiguration {

    /**
     * Store URL. It can be overridden with -Dstore.url=...
     */
    public static final String STORE_URL =
            System.getProperty("store.url", "https://www.demoblaze.com/");

    private TestConfiguration() {
    }
}
