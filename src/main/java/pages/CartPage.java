package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    //TC12
    By cartProducts = By.cssSelector(".cart_description");
    By prices = By.className("cart_price");
    By quantity = By.className("cart_quantity");
    By totalPrice = By.className("cart_total");

    //TC13
    By cartQuantity = By.cssSelector(".cart_quantity button:first-of-type");

    //TC14.15
    By registerLoginBtn = By.xpath("//u[contains(text(),'Register / Login')]");

    //TC17
    By cartPageTitle = By.xpath("//li[@class='active']");
    By emptyCartMessage = By.xpath("//b[text()='Cart is empty!']");

    //TC23
    By proceedToCheckout = By.cssSelector(".check_out");


    //TC12
    public int getNumberOfProducts() {
        return driver.findElements(cartProducts).size();
    }

    public boolean isPriceDisplayed() {
        return driver.findElements(prices).size() > 0;
    }

    public boolean isQuantityDisplayed() {
        return driver.findElements(quantity).size() > 0;
    }

    public boolean isTotalPriceDisplayed() {
        return driver.findElements(totalPrice).size() > 0;
    }

    public int getCartProductsCount() {
        return driver.findElements(cartProducts).size();
    }

    //TC13
    public String getProductQuantity() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement quantityElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartQuantity)
        );

        return quantityElement.getText().trim();
    }

    //TC14,15
    public void clickProceedToCheckout(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckout)).click();

    }

    public void clickRegisterLogin(){
        driver.findElement(registerLoginBtn).click();
    }

    //TC17
    public boolean isCartPageDisplayed() {
        return driver.findElement(cartPageTitle).isDisplayed();
    }

    public boolean isCartEmpty() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage));
        return driver.findElement(emptyCartMessage).isDisplayed();
    }

    //TC20
    public boolean areProductsInCart() {
        return driver.findElements(By.xpath("//tbody/tr")).size() > 0;
    }

    //TC22
    public boolean isProductDisplayedInCart() {
        return driver.findElement(By.xpath("//td[@class='cart_description']")).isDisplayed();
    }
}

