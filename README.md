# Automation Exercise UI Tests

This Java project uses Selenium WebDriver and TestNG to exercise 26 shopping and account workflows on [Automation Exercise](https://automationexercise.com/). Maven runs the suite and Surefire records the results.

## Latest full run

On 21 December 2026, the full suite completed in 5 minutes 48 seconds on macOS with Chrome 159, Java 25 and Selenium 4.35.0.

| Tests | Passed | Assertion failures | Errors | Skipped | Maven result |
|---:|---:|---:|---:|---:|---|
| 26 | 23 | 0 | 3 | 0 | BUILD FAILURE |

Three scenarios timed out after opening the cart. The contact form test passed in this run.

| Case | Scenario | What Selenium observed |
|---|---|---|
| TC13 | Verify product quantity | The quantity button did not become visible within 10 seconds. |
| TC16 | Log in before checkout | The cart page reported zero product rows and zero checkout buttons after 15 seconds. |
| TC24 | Download an invoice after purchase | The checkout button did not become clickable within 10 seconds. The test stopped before invoice download. |

The cause remains open. TC16 already waits for the confirmation dialog and for jQuery activity to finish. The next diagnostic is to compare the add-to-cart response, product ID and rendered cart contents in the same browser session. Keep screenshots and network traces local and redact cookies and account data before sharing.

## Coverage

| Cases | Workflows |
|---|---|
| 01–05 | Registration, valid and invalid login, logout and duplicate email |
| 06–09 | Contact form, test cases page, product details and search |
| 10–13 | Newsletter subscriptions, adding multiple items and verifying quantity |
| 14–17 | Registration and login at different checkout stages, order placement and item removal |
| 18–22 | Categories, brands, cart persistence after login, reviews and recommendations |
| 23–26 | Delivery and billing addresses, invoice download action and scrolling with or without the arrow |

## Local setup

Use JDK 24 or 25, Maven, Chrome and a compatible ChromeDriver. The project targets Java 24. Check the JDK Maven is using with `mvn -version`.

The suite interacts with a public practice site. Use synthetic data and a harmless upload fixture. Before running TC06 on another machine, review the machine-specific Desktop path passed to `uploadFile` and adapt it to the local fixture. Some tests create accounts, submit forms or place test orders.

From the directory containing `pom.xml`, compile the test sources with `mvn test-compile`.

Run the three cart scenarios together when investigating the timeouts.

```bash
mvn "-Dtest=RegisterUserTest#verifyProductQuantityInCart+verifyPlaceOrderLoginBeforeCheckout+downloadInvoiceAfterPurchaseOrder" test
```

Run the full suite with `mvn clean test`. Save any previous Surefire reports you need before cleaning. A focused run does not establish that all 26 scenarios pass together.

## Code and reports

- [BaseTest](src/test/java/BaseTest.java) starts a fresh Chrome session per test and filters third-party ad requests before navigation.
- [RegisterUserTest](src/test/java/RegisterUserTest.java) contains the scenarios and assertions. TC02, TC04 and TC05 depend on the account created by TC01.
- [Page objects](src/main/java/pages/) contain page locators and browser actions.
- [TestNG suite](26TestCases.xml) and [Maven configuration](pom.xml) define project and execution settings.
- Surefire writes local reports under `target/surefire-reports/`. Review `RegisterUserTest.txt` for stack traces. Keep generated reports out of source control.
