package com.demoblaze.steps;

import com.demoblaze.models.BuyerDetails;
import com.demoblaze.questions.TheConfirmationMessage;
import com.demoblaze.questions.TheProductsInTheCart;
import com.demoblaze.tasks.AddToCart;
import com.demoblaze.tasks.CompleteThePurchaseForm;
import com.demoblaze.tasks.ConfirmThePurchase;
import com.demoblaze.tasks.GoToTheCart;
import com.demoblaze.tasks.OpenTheStore;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import org.awaitility.Awaitility;

import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for the purchase scenario.
 */
public class PurchaseSteps {

    private static final Duration MAX_WAIT = Duration.ofSeconds(30);

    private Actor customer;
    private List<String> addedProducts = List.of();

    @Given("the customer opens the DemoBlaze store")
    public void theCustomerOpensTheStore() {
        customer = OnStage.theActorCalled("Customer");
        customer.wasAbleTo(OpenTheStore.thePage());
    }

    @When("the customer adds {string} and {string} to the cart")
    public void theCustomerAddsTwoProductsToTheCart(String firstProduct, String secondProduct) {
        addedProducts = List.of(firstProduct, secondProduct);
        customer.attemptsTo(
                AddToCart.theProduct(firstProduct),
                AddToCart.theProduct(secondProduct)
        );
    }

    @When("the customer reviews the cart")
    public void theCustomerReviewsTheCart() {
        customer.attemptsTo(GoToTheCart.fromTheStore());
    }

    @Then("the cart should contain {int} products")
    public void theCartShouldContainProducts(int expectedAmount) {
        // The cart page renders its rows asynchronously:
        // wait until every product is displayed before validating.
        List<String> productsInTheCart = Awaitility.await()
                .atMost(MAX_WAIT)
                .pollInterval(Duration.ofMillis(200))
                .until(() -> customer.asksFor(TheProductsInTheCart.displayed()),
                        products -> products.size() == expectedAmount);

        assertThat(productsInTheCart)
                .as("products in the cart")
                .hasSize(expectedAmount)
                .containsExactlyInAnyOrderElementsOf(addedProducts);
    }

    @When("the customer completes the purchase form with their details")
    public void theCustomerCompletesThePurchaseForm() {
        customer.attemptsTo(
                CompleteThePurchaseForm.withTheDetails(BuyerDetails.defaults())
        );
    }

    @When("the customer confirms the purchase")
    public void theCustomerConfirmsThePurchase() {
        customer.attemptsTo(ConfirmThePurchase.ofTheOrder());
    }

    @Then("they should see the confirmation message {string}")
    public void theyShouldSeeTheConfirmationMessage(String expectedMessage) {
        assertThat(customer.asksFor(TheConfirmationMessage.displayed()))
                .as("purchase confirmation message")
                .containsIgnoringCase(expectedMessage);
    }
}
