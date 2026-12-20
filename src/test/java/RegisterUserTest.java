import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class RegisterUserTest extends BaseTest {
    private String generatedEmail;

//TC1
    @Test(priority = 1)
    public void registerUser() {

        generatedEmail = "user" + System.currentTimeMillis() + "@gmail.com";

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        AccountInformationPage accountInfoPage = new AccountInformationPage(driver);

        // Verify home page
        Assert.assertTrue(homePage.isHomePageVisible());

        // Click Signup/Login
        homePage.clickSignupLogin();

        awaitVisible("input[name='name']");
        // Enter name & email
        signupLoginPage.enterName("Hendawy");
        signupLoginPage.enterEmail(generatedEmail);
        signupLoginPage.clickSignup();

        // Fill account info
        awaitRegistrationForm();
        accountInfoPage.fillAccountInfo();
        accountInfoPage.clickCreateAccount();

        // Verify account created
        Assert.assertTrue(accountInfoPage.isAccountCreatedVisible());
        accountInfoPage.clickContinue();

        // Verify logged in
        homePage.closeAdIfPresent();
        Assert.assertTrue(homePage.isLoggedInVisible());

        // Logout
        homePage.clickLogout();
    }
//TC2
    @Test(priority = 5,dependsOnMethods = "registerUser")
    public void loginUser() {

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);

        // Click Signup/Login
        homePage.clickSignupLogin();

        // Verify login page visible
        Assert.assertTrue(signupLoginPage.isLoginTextVisible());

        // Login with same email
        signupLoginPage.enterLoginEmail(generatedEmail);
        signupLoginPage.enterLoginPassword("Test@123");
        signupLoginPage.clickLogin();

        // Verify logged in
        Assert.assertTrue(homePage.isLoggedInVisible());

        // Delete account
        homePage.clickDeleteAccount();
        homePage.closeAdIfPresent();
        Assert.assertTrue(homePage.isAccountDeletedVisible());
        homePage.clickContinueAfterDelete();
    }
//TC3
    @Test(priority = 2)
    public void loginUserWithIncorrectCredentials() {

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);

        Assert.assertTrue(homePage.isHomePageVisible());

        homePage.clickSignupLogin();

        Assert.assertTrue(signupLoginPage.isLoginTextVisible());

        signupLoginPage.enterLoginEmail("wronguser@gmail.com");
        signupLoginPage.enterLoginPassword("WrongPassword123");
        signupLoginPage.clickLogin();

        Assert.assertTrue(signupLoginPage.isLoginErrorVisible());
    }
//TC4
    @Test(priority = 3,dependsOnMethods = "registerUser")
    public void logoutUser() {

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);

        // Navigate to Login
        homePage.clickSignupLogin();

        // Login using same generated email
        signupLoginPage.enterLoginEmail(generatedEmail);
        signupLoginPage.enterLoginPassword("Test@123");
        signupLoginPage.clickLogin();

        // Verify logged in
        Assert.assertTrue(homePage.isLoggedInVisible());

        // Click Logout
        homePage.clickLogout();

        // Verify redirected to login page
        Assert.assertTrue(signupLoginPage.isLoginTextVisible());
    }
//TC5
    @Test(priority = 4, dependsOnMethods = "registerUser")
    public void registerUserWithExistingEmail() {

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);

        // Verify home page
        Assert.assertTrue(homePage.isHomePageVisible());

        // Go to Signup/Login
        homePage.clickSignupLogin();

        // Verify signup section visible
        Assert.assertTrue(signupLoginPage.isNewUserSignupVisible());

        // Enter same email used in TC1
        signupLoginPage.enterName("Hendawy");
        signupLoginPage.enterEmail(generatedEmail);
        signupLoginPage.clickSignup();

        // Verify error message
        Assert.assertTrue(signupLoginPage.isEmailAlreadyExistErrorVisible());
    }
//TC6
    @Test(priority = 6)
    public void contactUsFormTest() {

        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);

        // Verify home page
        Assert.assertTrue(homePage.isHomePageVisible());

        // Click Contact Us
        homePage.clickContactUs();

        // Verify Get In Touch
        Assert.assertTrue(contactUsPage.isGetInTouchVisible());

        // Fill form
        contactUsPage.fillContactForm(
                "Hendawy",
                "hendawy@test.com",
                "Automation Test",
                "This is a test message");

        // Upload file
        contactUsPage.uploadFile("/Users/mac/Desktop");

        // Submit
        contactUsPage.clickSubmit();

        // Accept alert
        contactUsPage.acceptAlert();

        // Verify success
        Assert.assertTrue(contactUsPage.isSuccessMessageVisible());

        // Go back home
        contactUsPage.clickHome();
        var homeWait = new org.openqa.selenium.support.ui.WebDriverWait(
                driver, java.time.Duration.ofSeconds(15));
        homeWait.ignoring(org.openqa.selenium.StaleElementReferenceException.class)
                .withMessage(() -> "TC06: Home navigation incomplete. URL="
                        + driver.getCurrentUrl() + " | title=" + driver.getTitle())
                .until(d -> {
                    var url = java.net.URI.create(d.getCurrentUrl());
                    return ("automationexercise.com".equalsIgnoreCase(url.getHost())
                            || "www.automationexercise.com".equalsIgnoreCase(url.getHost()))
                            && "/".equals(url.getPath())
                            && !"google_vignette".equals(url.getFragment())
                            && homePage.isHomePageVisible()
                            && homePage.verifyHomePageVisible();
                });
        Assert.assertTrue(homePage.isHomePageVisible());
    }
//TC7
    @Test(priority = 7)
    public void verifyTestCasesPage() {

        HomePage homePage = new HomePage(driver);

        // Verify home page visible
        Assert.assertTrue(homePage.isHomePageVisible());

        // Click Test Cases
        homePage.clickTestCases();

        // Verify navigation successful
        Assert.assertTrue(homePage.isTestCasesPageVisible());
    }
//TC8
    @Test(priority = 8)
    public void verifyAllProductsAndProductDetailPage() {

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

        Assert.assertTrue(homePage.isHomePageVisible());

        homePage.clickProducts();

        Assert.assertTrue(productsPage.isAllProductsPageVisible());
        Assert.assertTrue(productsPage.isProductsListVisible());

        productsPage.clickFirstViewProduct();

        Assert.assertTrue(productDetailsPage.isProductDetailPageVisible());
        Assert.assertTrue(productDetailsPage.isProductDetailsVisible());
    }

// TC9
    @Test(priority = 9)
    public void verifySearchProduct() {

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        // Verify home page visible
        Assert.assertTrue(homePage.isHomePageVisible());

        // Click Products
        homePage.clickProducts();

        // Verify ALL PRODUCTS page
        Assert.assertTrue(productsPage.isAllProductsPageVisible());

        // Search product
        productsPage.searchProduct("Dress");

        // Verify searched products
        Assert.assertTrue(productsPage.isSearchedProductsVisible());
        Assert.assertTrue(productsPage.isSearchResultsVisible());

    }
//TC10
    @Test(priority = 10)
    public void verifySubscriptionInHomePage() {
        HomePage homePage = new HomePage(driver);

        //Verify home page visible
        Assert.assertTrue(homePage.isHomePageVisible());

        //Scroll to footer
        homePage.scrollToFooter();

        //Verify SUBSCRIPTION text
        Assert.assertTrue(homePage.isSubscriptionTextVisible());

        //Enter email and click arrow
        homePage.enterSubscriptionEmail("test123@gmail.com");
        homePage.clickSubscriptionArrow();

        //Verify success message
        Assert.assertTrue(homePage.isSubscriptionSuccessMessageVisible());

    }
//TC11
    @Test(priority = 11)
    public void verifySubscriptionInCartPage() {
        HomePage homePage = new HomePage(driver);

        // Verify home page visible
        Assert.assertTrue(homePage.isHomePageVisible());

        // Click Cart
        homePage.clickCart();

        // Scroll to footer
        homePage.scrollToFooter();

        // Verify SUBSCRIPTION text
        Assert.assertTrue(homePage.isSubscriptionTextVisible());

        // Enter email + click
        homePage.enterSubscriptionEmail("testcart123@gmail.com");
        homePage.clickSubscriptionArrow();

        // Verify success message
        Assert.assertTrue(homePage.isSubscriptionSuccessMessageVisible());
    }
    private void awaitCartConfirmation() {
        // Wait for the add-to-cart response and the modal transition before navigating.
        var modal = org.openqa.selenium.By.cssSelector("#cartModal a[href$='/view_cart']");
        var wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        wait.ignoring(org.openqa.selenium.StaleElementReferenceException.class)
            .withMessage(() -> "Missing cart confirmation at " + driver.getCurrentUrl())
            .until(d -> d.findElements(modal).stream().anyMatch(e -> e.isDisplayed() && e.isEnabled())
                && Boolean.TRUE.equals(((org.openqa.selenium.JavascriptExecutor) d)
                    .executeScript("return !window.jQuery || window.jQuery.active === 0;")));
    }

     //TC12
     @Test(priority = 12)
     public void addProductsInCart() {
         HomePage homePage = new HomePage(driver);
         ProductsPage productsPage = new ProductsPage(driver);
         CartPage cartPage = new CartPage(driver);

         Assert.assertTrue(homePage.isHomePageVisible());

         homePage.clickProducts();

         awaitProductsPage();
         productsPage.hoverAndAddFirstProduct();
         awaitCartConfirmation();
         productsPage.clickContinueShopping();
         wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                 .invisibilityOfElementLocated(org.openqa.selenium.By.id("cartModal")));

         productsPage.hoverAndAddSecondProduct();
         awaitCartConfirmation();
         productsPage.clickViewCart();
         waitForCartBeforeCheckout();

         // Verify two products added
         Assert.assertEquals(cartPage.getNumberOfProducts(), 2);

         // Verify price quantity total
         Assert.assertTrue(cartPage.isPriceDisplayed());
         Assert.assertTrue(cartPage.isQuantityDisplayed());
         Assert.assertTrue(cartPage.isTotalPriceDisplayed());

     }
    @Test(priority = 13)
    public void verifyProductQuantityInCart() {

        HomePage homePage = new HomePage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CartPage cartPage = new CartPage(driver);
        removeAds();

        Assert.assertTrue(homePage.verifyHomePageVisible());

        homePage.clickFirstViewProduct();

        Assert.assertTrue(productDetailsPage.isProductDetailsDisplayed());

        productDetailsPage.setQuantity("4");

        productDetailsPage.clickAddToCart();

        productDetailsPage.clickViewCart();
        homePage.clickCart();

        Assert.assertEquals(cartPage.getProductQuantity(), "4");
    }
    @Test(priority = 14)
    public void verifyPlaceOrderRegisterWhileCheckout() {
        registerDuringCheckout();
    }

    private void registerDuringCheckout() {

        HomePage homePage = new HomePage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CartPage cartPage = new CartPage(driver);
        removeAds();

        Assert.assertTrue(homePage.verifyHomePageVisible());
        homePage.clickFirstViewProduct();

        Assert.assertTrue(productDetailsPage.isProductDetailsDisplayed());
        productDetailsPage.setQuantity("4");

        productDetailsPage.clickAddToCart();
        productDetailsPage.clickViewCart();
        homePage.clickCart();

        Assert.assertEquals(cartPage.getProductQuantity(), "4");
        Assert.assertEquals(cartPage.getCartProductsCount(), 1);

        cartPage.clickProceedToCheckout();
        cartPage.clickRegisterLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        signupLoginPage.enterName("Mohamed");
        signupLoginPage.enterEmail("mohamed" + System.currentTimeMillis() + "@test.com");
        signupLoginPage.clickSignup();

        AccountInformationPage accountPage = new AccountInformationPage(driver);
        awaitRegistrationForm();
        accountPage.fillAccountInfo();
        accountPage.clickCreateAccount();

        Assert.assertTrue(accountPage.isAccountCreatedVisible());
        accountPage.clickContinue();

        Assert.assertTrue(homePage.isUserLoggedInVisible());

        homePage.clickCart();
        cartPage.clickProceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterComment("Test Order");
        checkoutPage.clickPlaceOrder();

        PaymentPage paymentPage = new PaymentPage(driver);

        Assert.assertTrue(paymentPage.isPaymentPageVisible());
        removeAds();
        paymentPage.fillPaymentDetails();
        paymentPage.clickPay();

        Assert.assertTrue(paymentPage.isOrderSuccessVisible());
        homePage.clickContinue();

        homePage.clickDeleteAccount();;
        Assert.assertTrue(homePage.isAccountDeletedVisible());
        homePage.clickContinueAfterDelete();
    }
    @Test(priority = 15)
    public void verifyPlaceOrderRegisterBeforeCheckout() {
        registerBeforeCheckout();
    }

    private void registerBeforeCheckout() {

        HomePage homePage = new HomePage(driver);

        // Register first
        homePage.clickSignupLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        signupLoginPage.enterName("Mohamed");
        signupLoginPage.enterEmail("mohamed" + System.currentTimeMillis() + "@test.com");
        signupLoginPage.clickSignup();

        AccountInformationPage accountPage = new AccountInformationPage(driver);
        awaitRegistrationForm();
        accountPage.fillAccountInfo();
        accountPage.clickCreateAccount();

        homePage.closeAdIfPresent();

        Assert.assertTrue(accountPage.isAccountCreatedVisible());
        accountPage.clickContinue();

        Assert.assertTrue(homePage.isUserLoggedInVisible());

        // add product
        homePage.clickFirstViewProduct();

        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        productDetailsPage.setQuantity("4");
        productDetailsPage.clickAddToCart();
        awaitCartConfirmation();
        productDetailsPage.clickViewCart();

        CartPage cartPage = new CartPage(driver);
        waitForCartBeforeCheckout();
        Assert.assertEquals(cartPage.getProductQuantity(), "4", "Unexpected quantity before checkout");
        cartPage.clickProceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterComment("Test Order");
        checkoutPage.clickPlaceOrder();

        PaymentPage paymentPage = new PaymentPage(driver);
        Assert.assertTrue(paymentPage.isPaymentPageVisible());
        paymentPage.fillPaymentDetails();
        paymentPage.clickPay();

         Assert.assertTrue(paymentPage.isOrderSuccessVisible());
         homePage.clickContinue();

         homePage.clickDeleteAccount();;
         Assert.assertTrue(homePage.isAccountDeletedVisible());
         homePage.clickContinueAfterDelete();
    }

    @Test(priority = 16)
    public void verifyPlaceOrderLoginBeforeCheckout() {
        loginBeforeCheckout();
    }

    private void loginBeforeCheckout() {

        String testEmail = "qa-" + java.util.UUID.randomUUID() + "@example.com";

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        AccountInformationPage accountInfoPage = new AccountInformationPage(driver);

        // Verify home page
        Assert.assertTrue(homePage.isHomePageVisible());

        // Click Signup/Login
        homePage.clickSignupLogin();

        // Enter name & email
        signupLoginPage.enterName("Hendawy");
        signupLoginPage.enterEmail(testEmail);
        signupLoginPage.clickSignup();

        // Fill account info
        awaitRegistrationForm();
        accountInfoPage.fillAccountInfo();
        accountInfoPage.clickCreateAccount();

        // Verify account created
        Assert.assertTrue(accountInfoPage.isAccountCreatedVisible());
        accountInfoPage.clickContinue();
        homePage.closeAdIfPresent();

        // Verify logged in
        Assert.assertTrue(homePage.isLoggedInVisible());

        // Logout
        homePage.clickLogout();

        // Login Again
        signupLoginPage.enterLoginEmail(testEmail);
        signupLoginPage.enterLoginPassword("Test@123");
        signupLoginPage.clickLogin();

        Assert.assertTrue(homePage.isUserLoggedInVisible());

        // Add Product
        homePage.clickFirstViewProduct();

        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        productDetailsPage.setQuantity("1");
        productDetailsPage.clickAddToCart();
        awaitCartConfirmation();
        productDetailsPage.clickViewCart();

        CartPage cartPage = new CartPage(driver);
        waitForCartBeforeCheckout();
        Assert.assertEquals(cartPage.getCartProductsCount(), 1, "Expected one cart item");
        Assert.assertEquals(cartPage.getProductQuantity(), "1", "Unexpected cart quantity");
        cartPage.clickProceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterComment("Test Order");
        checkoutPage.clickPlaceOrder();

        // Payment
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.fillPaymentDetails();
        paymentPage.clickPay();

        Assert.assertTrue(paymentPage.isOrderSuccessVisible());

        homePage.clickDeleteAccount();
    }

    private void waitForCartBeforeCheckout() {
        var rows = org.openqa.selenium.By.cssSelector("#cart_info_table tbody tr[id^='product-']");
        var checkout = org.openqa.selenium.By.cssSelector(".check_out");
        var wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        wait.ignoring(org.openqa.selenium.StaleElementReferenceException.class)
            .withMessage(() -> "Cart not ready. URL=" + driver.getCurrentUrl()
                    + " | product rows=" + driver.findElements(rows).size()
                    + " | checkout buttons=" + driver.findElements(checkout).size())
            .until(d -> "/view_cart".equals(java.net.URI.create(d.getCurrentUrl()).getPath())
                    && d.findElements(rows).stream().anyMatch(e -> e.isDisplayed())
                    && d.findElements(checkout).stream().anyMatch(e -> e.isDisplayed() && e.isEnabled()));
    }

    @Test(priority = 17)
    public void verifyRemoveProductsFromCart() {

        // Verify home page
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageVisible());

        // Add product
        homePage.clickFirstViewProduct();

        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        productDetailsPage.setQuantity("1");
        productDetailsPage.clickAddToCart();
        productDetailsPage.clickViewCart();

        // Verify cart page
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isCartPageDisplayed());

        // Verify product removed
        Assert.assertTrue(cartPage.isCartEmpty());
    }
    @Test(priority = 18)
    public void verifyViewCategoryProducts() {
        verifyCategoryNavigation();
    }

    private void verifyCategoryNavigation() {

        HomePage homePage = new HomePage(driver);

        // Verify home page visible
        Assert.assertTrue(homePage.isHomePageVisible());

        // Verify categories visible
        Assert.assertTrue(homePage.areCategoriesVisible());

        // Click Women category
        homePage.clickWomenCategory();

        // Click Dress
        homePage.clickWomenDressSubCategory();

        // Verify Women category page
        homePage.waitForCategory("/category_products/1", "Women - Dress Products");

        // Click Men category
        homePage.clickMenCategory();

        // Click Tshirts
        homePage.clickMenTshirtsSubCategory();

        //  Verify Men category page
        homePage.waitForCategory("/category_products/3", "Men - Tshirts Products");
    }
    @Test(priority = 19)
    public void verifyViewAndCartBrandProducts() {

        HomePage homePage = new HomePage(driver);

        homePage.clickProducts();

        ProductsPage productsPage = new ProductsPage(driver);

        Assert.assertTrue(productsPage.areBrandsVisible());

        productsPage.clickFirstBrand();

        Assert.assertTrue(productsPage.getBrandTitle().toLowerCase().contains("brand"));
        Assert.assertTrue(productsPage.areProductsVisible());

        productsPage.clickSecondBrand();

        Assert.assertTrue(productsPage.getBrandTitle().toLowerCase().contains("brand"));
        Assert.assertTrue(productsPage.areProductsVisible());
    }
    @Test(priority = 20)
    public void verifySearchProductsAndCartAfterLogin() {
        checkCartAfterLogin();
    }

    private void checkCartAfterLogin() {

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);

        String email = "cart-" + java.util.UUID.randomUUID() + "@example.com";
        homePage.clickSignupLogin();
        signupLoginPage.enterName("CartTest");
        signupLoginPage.enterEmail(email);
        signupLoginPage.clickSignup();
        AccountInformationPage account = new AccountInformationPage(driver);
        awaitRegistrationForm();
        account.fillAccountInfo();
        account.clickCreateAccount();
        Assert.assertTrue(account.isAccountCreatedVisible());
        account.clickContinue();
        Assert.assertTrue(homePage.isLoggedInVisible());
        homePage.clickLogout();
        awaitVisible("input[data-qa='login-email']");

        homePage.clickProducts();
        awaitProductsPage();

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isAllProductsVisible());

        productsPage.searchProduct("Top");
        Assert.assertTrue(productsPage.isSearchedProductsVisible());

        productsPage.addAllSearchedProductsToCart();

        homePage.clickCart();
        waitForCartBeforeCheckout();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.areProductsInCart());

        var beforeLogin = cartItemIds();
        Assert.assertFalse(beforeLogin.isEmpty(), "Expected search results in cart");
        homePage.clickSignupLogin();
        signupLoginPage.enterLoginEmail(email);
        signupLoginPage.enterLoginPassword("Test@123");
        signupLoginPage.clickLogin();
        Assert.assertTrue(homePage.isLoggedInVisible(), "TC20 login failed");

        homePage.clickCart();
        waitForCartBeforeCheckout();

        Assert.assertTrue(cartPage.areProductsInCart());
        Assert.assertEquals(cartItemIds(), beforeLogin, "Cart changed after login");
        homePage.clickDeleteAccount();
        Assert.assertTrue(homePage.isAccountDeletedVisible());
    }

    private java.util.List<String> cartItemIds() {
        return driver.findElements(org.openqa.selenium.By.cssSelector("#cart_info_table tr[id^='product-']"))
                .stream().map(row -> row.getDomAttribute("id")).sorted().toList();
    }

    private void awaitVisible(String selector) {
        var wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        wait.withMessage(() -> "Missing " + selector + " at " + driver.getCurrentUrl())
            .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
                    org.openqa.selenium.By.cssSelector(selector)));
    }

    private void awaitRegistrationForm() {
        var gender = org.openqa.selenium.By.id("id_gender1");
        var error = org.openqa.selenium.By.cssSelector("form[action*='signup'] p[style*='red'], .signup-form .alert-danger");
        var wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        wait.ignoring(org.openqa.selenium.StaleElementReferenceException.class)
            .withMessage(() -> "Registration form unavailable: #id_gender1 | URL="
                    + driver.getCurrentUrl() + " | title=" + driver.getTitle())
            .until(d -> {
                for (var message : d.findElements(error)) {
                    if (message.isDisplayed() && !message.getText().isBlank()) {
                        Assert.fail("Signup rejected: " + message.getText());
                    }
                }
                return d.findElements(gender).stream().anyMatch(e -> e.isDisplayed() && e.isEnabled());
            });
    }

    private void awaitProductsPage() {
        awaitVisible("#search_product");
        awaitVisible(".features_items h2.title");
    }

    @Test(priority = 21)
    public void verifyAddReviewOnProduct() {
        submitProductReview();
    }

    private void submitProductReview() {

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        homePage.clickProducts();
        awaitProductsPage();

        Assert.assertTrue(productsPage.isAllProductsVisible());

        productsPage.clickFirstViewProduct();

        Assert.assertTrue(productsPage.isWriteReviewVisible());

        productsPage.submitReview(
                "Mohamed",
                "mohamed@test.com",
                "This product is very good!"
        );

        Assert.assertTrue(productsPage.isReviewSuccessMessageVisible());
    }
    @Test(priority = 22)
    public void addToCartFromRecommendedItems() {

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.scrollToBottom();

        Assert.assertTrue(homePage.isRecommendedItemsVisible());

        homePage.clickAddToCartOnRecommended();

        homePage.clickViewCart();

        Assert.assertTrue(cartPage.isProductDisplayedInCart());
    }
    // TC23
    @Test(priority = 23)
    public void verifyAddressDetailsInCheckoutPage() {
        checkCheckoutAddresses();
    }

    private void checkCheckoutAddresses() {

        generatedEmail = "user" + System.currentTimeMillis() + "@gmail.com";

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        AccountInformationPage accountInfoPage = new AccountInformationPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Register
        homePage.clickSignupLogin();

        signupLoginPage.enterName("Hendawy");
        signupLoginPage.enterEmail(generatedEmail);
        signupLoginPage.clickSignup();

        awaitRegistrationForm();
        accountInfoPage.fillAccountInfo();
        accountInfoPage.clickCreateAccount();
        accountInfoPage.clickContinue();

        Assert.assertTrue(homePage.isUserLoggedInVisible());

        //Add Product
        homePage.clickFirstViewProduct();

        productDetailsPage.setQuantity("1");
        productDetailsPage.clickAddToCart();
        productDetailsPage.clickViewCart();

        waitForCartBeforeCheckout();
        Assert.assertTrue(cartPage.isCartPageDisplayed());

        cartPage.clickProceedToCheckout();

        //Verify Address
        String name = "Hendawy";
        Assert.assertTrue(checkoutPage.isDeliveryAddressCorrect(name));
        Assert.assertTrue(checkoutPage.isBillingAddressCorrect(name));

        // Delete Account
        homePage.clickDeleteAccount();
        Assert.assertTrue(homePage.isAccountDeletedVisible());
    }

    @Test(priority = 24)
    public void downloadInvoiceAfterPurchaseOrder() {
        purchaseAndDownloadInvoice();
    }

    private void purchaseAndDownloadInvoice() {

        String testEmail = "qa-" + java.util.UUID.randomUUID() + "@example.com";

        HomePage homePage = new HomePage(driver);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        AccountInformationPage accountInfoPage = new AccountInformationPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        CartPage cartPage = new CartPage(driver);
        PaymentPage paymentPage = new PaymentPage(driver);

        homePage.clickSignupLogin();

        signupLoginPage.enterName("Hendawy");
        signupLoginPage.enterEmail(testEmail);
        signupLoginPage.clickSignup();

        awaitRegistrationForm();
        accountInfoPage.fillAccountInfo();
        accountInfoPage.clickCreateAccount();
        accountInfoPage.clickContinue();

        Assert.assertTrue(homePage.isUserLoggedInVisible());

        homePage.clickFirstViewProduct();

        productDetailsPage.setQuantity("1");
        productDetailsPage.clickAddToCart();
        productDetailsPage.clickViewCart();

        cartPage.clickProceedToCheckout();

        checkoutPage.enterComment("Test Order 24");
        checkoutPage.clickPlaceOrder();

        paymentPage.fillPaymentDetails();
        paymentPage.clickPay();

        Assert.assertTrue(paymentPage.isOrderSuccessVisible());

        paymentPage.clickDownloadInvoice();
        paymentPage.clickContinue();

        homePage.clickDeleteAccount();
    }
    @Test(priority = 25)
    public void verifyScrollUpUsingArrowButton() {
        checkScrollArrow();
    }

    private void checkScrollArrow() {

        HomePage homePage = new HomePage(driver);

        // Verify home page visible
        Assert.assertTrue(homePage.isHomePageVisible());

        // Scroll down
        homePage.scrollToBottom();

        // Verify Subscription visible
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .withMessage("Footer did not come into view")
                .until(d -> homePage.isSubscriptionVisible() && Boolean.TRUE.equals(
                        ((org.openqa.selenium.JavascriptExecutor) d).executeScript(
                            "const footer = document.querySelector('#footer');" +
                            "return window.scrollY > 5 && footer && footer.getBoundingClientRect().top < innerHeight;")));

        // Click arrow
        homePage.clickScrollUpArrow();

        // Verify page scrolled up
        Assert.assertTrue(homePage.isTopTextVisible());
    }
    @Test(priority = 26)
    public void verifyScrollUpWithoutArrowButton() throws InterruptedException {

        HomePage homePage = new HomePage(driver);

        // Verify home page visible
        Assert.assertTrue(homePage.isHomePageVisible());

        // Scroll down to bottom
        homePage.scrollToBottom();
        Thread.sleep(2000);

        // Verify Subscription visible
        Assert.assertTrue(homePage.isSubscriptionVisible());

        // Scroll up to top (WITHOUT arrow)
        homePage.scrollToTop();
        Thread.sleep(2000);

        // Verify page scrolled up
        Assert.assertTrue(homePage.isTopTextVisible());
    }
}