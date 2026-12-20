# Automation Exercise UI Tests

This Java project uses Selenium WebDriver and TestNG to exercise 26 shopping and account workflows on [Automation Exercise](https://automationexercise.com/). Maven runs the suite and Surefire records the results.

[View all 26 test cases and their results](TEST-CASES.md)

## Latest full run

**26 of 26 tests passed** on 21 December 2026 using TestNG on macOS with Java 25 and Chrome 159. IntelliJ IDEA reported 7m 38s for the run. Allure recorded 7m 28s from the first test start to the last test finish.

![Allure overview showing 26 tests and a 100% pass rate](docs/allure-overview.png)

<details>
<summary>IntelliJ IDEA test runner</summary>

![IntelliJ IDEA showing all 26 tests passing in 7 minutes 38 seconds](docs/testng-26-passed.png)

</details>

<details>
<summary>Previous Maven run and cart timeouts</summary>

The previous Maven run passed 23 tests and recorded three timeouts in TC13, TC16 and TC24. During troubleshooting, the cart page displayed a “queue full” message. All three scenarios passed in the IntelliJ run above. The cause of each earlier timeout remains unconfirmed.

</details>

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

To run just the three cart scenarios, use the following command.

```bash
mvn "-Dtest=RegisterUserTest#verifyProductQuantityInCart+verifyPlaceOrderLoginBeforeCheckout+downloadInvoiceAfterPurchaseOrder" test
```

Run the full suite with `mvn clean test`. Save any previous Surefire reports you need before cleaning.

## Code and reports

- [BaseTest](src/test/java/BaseTest.java) starts a fresh Chrome session per test and filters third-party ad requests before navigation.
- [RegisterUserTest](src/test/java/RegisterUserTest.java) contains the scenarios and assertions. TC02, TC04 and TC05 depend on the account created by TC01.
- [Page objects](src/main/java/pages/) contain page locators and browser actions.
- [TestNG suite](26TestCases.xml) and [Maven configuration](pom.xml) define project and execution settings.
- Surefire writes local reports under `target/surefire-reports/`. Review `RegisterUserTest.txt` for stack traces. Keep generated reports out of source control.
