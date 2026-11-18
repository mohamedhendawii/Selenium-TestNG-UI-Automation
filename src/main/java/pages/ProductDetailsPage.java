package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductDetailsPage {
    WebDriver driver;
    WebDriverWait wait;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));
    }

    //TC8
    By productName = By.xpath("//div[@class='product-information']/h2");
    By category = By.xpath("//p[contains(.,'Category')]");
    By price = By.xpath("//div[@class='product-information']//span/span");
    By availability = By.xpath("//b[contains(text(),'Availability')]");
    By condition = By.xpath("//b[contains(text(),'Condition')]");
    By brand = By.xpath("//b[contains(text(),'Brand')]");

    //TC13،14
    By quantityInput = By.xpath("//input[@type='number']");
    By addToCartBtn = By.cssSelector("button.btn.btn-default.cart");
    By viewCartBtn = By.xpath("//a[@href='/view_cart']");

    //TC8
    public boolean isProductDetailPageVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));
        return driver.getCurrentUrl().contains("product_details");
    }

    public boolean isProductDetailsVisible() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));

        return driver.findElement(productName).isDisplayed() &&
                driver.findElement(category).isDisplayed() &&
                driver.findElement(price).isDisplayed() &&
                driver.findElement(availability).isDisplayed() &&
                driver.findElement(condition).isDisplayed() &&
                driver.findElement(brand).isDisplayed();
    }

    public boolean isProductDetailsDisplayed() {
        return driver.findElements(quantityInput).size() > 0;
    }

    public void setQuantity(String quantity) {
        WebElement qty = driver.findElement(quantityInput);
        qty.clear();
        qty.sendKeys(quantity);
    }

    public void clickAddToCart() {

        WebElement element = driver.findElement(addToCartBtn);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void clickViewCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(viewCartBtn)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);

    }
}
