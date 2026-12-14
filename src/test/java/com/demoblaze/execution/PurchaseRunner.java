package com.demoblaze.execution;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Test runner. Run it with Gradle:
 * ./gradlew clean test
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.demoblaze",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true
)
public class PurchaseRunner {
}
