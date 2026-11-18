package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    //TC1,2,3,4,5
     By signupLoginBtn = By.xpath("//a[contains(text(),'Signup / Login')]");

    //TC6
     By contactUsButton = By.xpath("//a[contains(text(),'Contact us')]");

    //TC7
     By testCasesButton = By.linkText("Test Cases");
     By testCasesTitle = By.xpath("//h2[@class='title text-center']");

     //TC8
     By productsButton = By.xpath("//a[@href='/products']");

     //TC10
     By subscriptionText = By.xpath("//h2[text()='Subscription']");
     By subscriptionEmail = By.id("susbscribe_email");
     By subscriptionButton = By.id("subscribe");
     By subscriptionSuccessMsg = By.xpath("//*[contains(text(),'You have been successfully subscribed!')]");
     By footer = By.tagName("footer");

     //TC11
     By cartButton = By.xpath("//a[@href='/view_cart']");

     //TC12
     By homeLogo = By.cssSelector("img[alt='Website for automation practice']");
     By productsBtn = By.xpath("//a[@href='/products']");

     //TC13
     By firstViewProduct = By.xpath("(//a[contains(text(),'View Product')])[1]");

     //TC14
     By loggedInUser = By.xpath("//*[contains(.,'Logged in as')]");
     By deleteAccountBtn = By.xpath("//a[contains(text(),'Delete Account')]");
     By continueBtn = By.xpath("//a[@data-qa='continue-button']");
     By logoutBtn = By.xpath("//a[contains(text(),'Logout')]");


    //TC18
     By womenCategory = By.xpath("//a[contains(@href,'#Women')]");
     By womenDress = By.xpath("//a[contains(@href,'/category_products/1')]");
     By menCategory = By.xpath("//a[contains(@href,'#Men')]");
     By menTshirts = By.xpath("//a[contains(@href,'/category_products/3')]");
     By categoryTitle = By.xpath("//h2[@class='title text-center']");

     //TC25
     By scrollUpArrow = By.id("scrollUp");
     By topText = By.xpath("//*[contains(text(),'Full-Fledged practice website')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageVisible() {
        return driver.getTitle().contains("Automation");
    }

    public void clickSignupLogin() {
        driver.findElement(signupLoginBtn).click();
    }

    public boolean isLoggedInVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement loggedUser = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//a[contains(.,'Logged in as')]")
                    )
            );
            return loggedUser.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickDeleteAccount() {
        driver.findElement(deleteAccountBtn).click();
    }

    public boolean isAccountDeletedVisible() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement deletedMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[@data-qa='account-deleted']")
                )
        );

        return deletedMessage.isDisplayed();
    }

    public void clickContinueAfterDelete() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(continueBtn)
        );
        btn.click();
    }

    public void clickLogout() {
        driver.findElement(logoutBtn).click();
    }

    //TC6
    public void clickContactUs() {
        driver.findElement(contactUsButton).click();
    }

    //TC7
    public void clickTestCases() {
        driver.findElement(testCasesButton).click();
    }

    public boolean isTestCasesPageVisible() {
        return driver.findElement(testCasesTitle).isDisplayed();
    }

    //TC8
    public void clickProducts() {
        driver.findElement(productsButton).click();
    }

    //TC10
    public void scrollToFooter() {
        WebElement footerElement = driver.findElement(footer);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", footerElement);
    }

    public boolean isSubscriptionTextVisible() {
        return driver.findElement(subscriptionText).isDisplayed();
    }

    public void enterSubscriptionEmail(String email) {
        driver.findElement(subscriptionEmail).clear();
        driver.findElement(subscriptionEmail).sendKeys(email);
    }

    public void clickSubscriptionArrow() {
        driver.findElement(subscriptionButton).click();
    }

    public boolean isSubscriptionSuccessMessageVisible() {
        return driver.findElement(subscriptionSuccessMsg).isDisplayed();
    }

    //TC11
    public void clickCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(cartButton)
        );

        cart.click();
    }

    //TC12
    public boolean verifyHomePageVisible() {
        return driver.findElement(homeLogo).isDisplayed();
    }

    //TC13
    public void clickFirstViewProduct() {

        WebElement element = driver.findElement(firstViewProduct);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
    }

    //TC14
    public boolean isUserLoggedInVisible(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUser));
        return driver.findElement(loggedInUser).isDisplayed();
    }

    public void clickContinue(){
        driver.findElement(continueBtn).click();
    }

    //TC18
    public boolean areCategoriesVisible() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement categories = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[text()='Category']")
                )
        );

        return categories.isDisplayed();
    }

    public void clickWomenCategory() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(womenCategory));
        driver.findElement(womenCategory).click();
    }

    public void clickWomenDressSubCategory() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(womenDress));
        wait.until(ExpectedConditions.elementToBeClickable(womenDress));
        driver.findElement(womenDress).click();
    }

    public void clickMenCategory() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(menCategory));
        driver.findElement(menCategory).click();
    }

    public void clickMenTshirtsSubCategory() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(menTshirts));
        wait.until(ExpectedConditions.elementToBeClickable(menTshirts));
        driver.findElement(menTshirts).click();
    }

    public String getCategoryTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOfElementLocated(categoryTitle)
        ));

        return driver.findElement(categoryTitle).getText();
    }

    //TC22
    public void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public boolean isRecommendedItemsVisible() {
        return driver.findElement(By.xpath("//h2[contains(text(),'recommended')]")).isDisplayed();
    }

    public void clickAddToCartOnRecommended() {
        driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[last()]")).click();
    }

    public void clickViewCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement viewCart = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//u[text()='View Cart']"))
        );

        viewCart.click();
    }

    //TC25
    public void clickScrollUpArrow() {
        driver.findElement(scrollUpArrow).click();
    }

    public boolean isTopTextVisible() {
        return driver.findElement(topText).isDisplayed();
    }

    public boolean isSubscriptionVisible() {
        return driver.findElement(subscriptionText).isDisplayed();
    }

    //TC26
    public void scrollToTop() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0)");
    }
}
