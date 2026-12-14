# DemoBlaze — BDD tests with Serenity BDD

Acceptance test for the [DemoBlaze](https://www.demoblaze.com) store, written in English
with **Cucumber**, **Serenity BDD** and the **Screenplay** pattern. The project is built
with **Gradle** (via the Gradle Wrapper).

## Scenario covered

```gherkin
Scenario: Buy two products and complete the payment form
  Given the customer opens the DemoBlaze store
  When the customer adds "Samsung galaxy s6" and "Nokia lumia 1520" to the cart
  And the customer reviews the cart
  Then the cart should contain 2 products
  When the customer completes the purchase form with their details
  And the customer confirms the purchase
  Then they should see the confirmation message "Thank you for your purchase!"
```

The scenario also checks that the cart contains exactly the two added products
and that the confirmation message with the order details is displayed.

## Requirements

- **JDK 21** (the build uses a Java 21 toolchain).
- **Google Chrome** installed.
- **Internet connection**: Gradle downloads the dependencies, Serenity resolves
  ChromeDriver automatically and the DemoBlaze store is online.

You do not need Gradle or Maven installed: the project includes the **Gradle Wrapper**
(`gradlew`).

## How to run it

```bash
cd /home/formos/Documents/SJZR/demoblaze-serenity

# Runs the tests in headless mode (default)
./gradlew clean test

# Runs the tests with a visible browser
./gradlew clean test -Dheadless.mode=false

# Runs the tests again without cleaning previous results
./gradlew test --rerun-tasks
```

On Windows use `gradlew.bat` instead of `./gradlew`.

You can also point the tests to a different URL:

```bash
./gradlew clean test -Dstore.url=https://www.demoblaze.com/
```

## Report

The `test` task is finalized by the `aggregate` task, so the Serenity HTML report is
generated automatically (even if the tests fail) at:

```
target/site/serenity/index.html
```

You can also generate it on its own:

```bash
./gradlew aggregate
```

The report includes the steps, the screenshots and the order details.

## Project structure

```
build.gradle                 # Dependencies, test task and Serenity plugin
settings.gradle              # Project name
gradlew / gradlew.bat        # Gradle Wrapper
gradle/wrapper/              # Wrapper configuration
src/test/
├── java/com/demoblaze/
│   ├── configuration/  TestConfiguration.java   # Store URL
│   ├── execution/      PurchaseRunner.java      # Cucumber + Serenity runner
│   ├── hooks/          ScenarioSetup            # Actor stage (OnlineCast)
│   ├── interactions/   AcceptTheAlert, ClearTheCookies
│   ├── models/         BuyerDetails             # Purchase form data
│   ├── pages/          HomePage, ProductPage, CartPage, OrderForm
│   ├── questions/      TheProductsInTheCart, TheConfirmationMessage
│   ├── steps/          PurchaseSteps            # Step definitions
│   └── tasks/          OpenTheStore, AddToCart, GoToTheCart,
│                       CompleteThePurchaseForm, ConfirmThePurchase
└── resources/
    ├── features/purchase_demoblaze.feature      # Gherkin scenario
    ├── serenity.conf                            # Browser, base URL and waits
    └── logback-test.xml
```

## Implementation notes

- **Native alerts**: when a product is added, DemoBlaze shows a browser alert
  ("Product added"); the `AcceptTheAlert` interaction waits for it and accepts it.
- **Overlapped navigation bar**: the store's carousel can cover the top menu, so the
  "Cart" link is clicked with JavaScript to avoid "element click intercepted" errors.
- **Empty cart on every run**: DemoBlaze identifies the cart with a cookie, so
  `OpenTheStore` deletes the cookies and reloads the page before starting.
- **Asynchronous loading**: the product list and the cart rows are rendered by
  JavaScript; tasks use explicit waits and the cart validation waits (with
  Awaitility) until every row is displayed.
- **Locators**: selectors that could also be parsed as XPath are written as
  explicit XPath (Serenity decides between CSS and XPath based on the syntax).
- **Configurable headless mode**: `-Dheadless.mode=false`.
