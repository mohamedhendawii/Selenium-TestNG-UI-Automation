# Automation Exercise · 26 UI test cases

**26 passed · 0 failed · 0 skipped** &nbsp; | &nbsp; 21 December 2026

[Allure overview](docs/allure-overview.png) · [IntelliJ results](docs/testng-26-passed.png) · [Test code](src/test/java/RegisterUserTest.java)

Case numbers identify scenarios. TestNG uses priorities and dependencies to determine execution order.

## Accounts

| ID | Scenario | TestNG method | Result |
|---|---|---|---|
| TC01 | Register a new account | `registerUser` | ✅ Passed |
| TC02 | Sign in with valid credentials | `loginUser` | ✅ Passed |
| TC03 | Reject an incorrect email or password | `loginUserWithIncorrectCredentials` | ✅ Passed |
| TC04 | Sign out of an active account | `logoutUser` | ✅ Passed |
| TC05 | Reject registration with an existing email | `registerUserWithExistingEmail` | ✅ Passed |

## Forms, navigation and product search

| ID | Scenario | TestNG method | Result |
|---|---|---|---|
| TC06 | Submit the Contact Us form with an upload | `contactUsFormTest` | ✅ Passed |
| TC07 | Open the Test Cases page | `verifyTestCasesPage` | ✅ Passed |
| TC08 | Browse all products and open product details | `verifyAllProductsAndProductDetailPage` | ✅ Passed |
| TC09 | Search for a product | `verifySearchProduct` | ✅ Passed |
| TC10 | Subscribe from the home page | `verifySubscriptionInHomePage` | ✅ Passed |
| TC11 | Subscribe from the cart | `verifySubscriptionInCartPage` | ✅ Passed |

## Cart and checkout

| ID | Scenario | TestNG method | Result |
|---|---|---|---|
| TC12 | Add multiple products to the cart | `addProductsInCart` | ✅ Passed |
| TC13 | Check the quantity in the cart | `verifyProductQuantityInCart` | ✅ Passed |
| TC14 | Register during checkout and place an order | `verifyPlaceOrderRegisterWhileCheckout` | ✅ Passed |
| TC15 | Register before checkout and place an order | `verifyPlaceOrderRegisterBeforeCheckout` | ✅ Passed |
| TC16 | Sign in before checkout and place an order | `verifyPlaceOrderLoginBeforeCheckout` | ✅ Passed |
| TC17 | Remove a product from the cart | `verifyRemoveProductsFromCart` | ✅ Passed |

## Product discovery and reviews

| ID | Scenario | TestNG method | Result |
|---|---|---|---|
| TC18 | Browse products by category | `verifyViewCategoryProducts` | ✅ Passed |
| TC19 | Switch between two brands and view their products | `verifyViewAndCartBrandProducts` | ✅ Passed |
| TC20 | Check that searched products stay in the cart after login | `verifySearchProductsAndCartAfterLogin` | ✅ Passed |
| TC21 | Submit a product review | `verifyAddReviewOnProduct` | ✅ Passed |
| TC22 | Add a recommended item to the cart | `addToCartFromRecommendedItems` | ✅ Passed |

## Addresses, invoices and scrolling

| ID | Scenario | TestNG method | Result |
|---|---|---|---|
| TC23 | Check delivery and billing addresses at checkout | `verifyAddressDetailsInCheckoutPage` | ✅ Passed |
| TC24 | Place an order and click Download Invoice | `downloadInvoiceAfterPurchaseOrder` | ✅ Passed |
| TC25 | Return to the top using the arrow | `verifyScrollUpUsingArrowButton` | ✅ Passed |
| TC26 | Return to the top without the arrow | `verifyScrollUpWithoutArrowButton` | ✅ Passed |

TC24 checks the order confirmation and clicks the invoice link. It does not verify the downloaded file.
