package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    public WebDriver driver;
    public WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    //TC14
    By commentTextArea = By.name("message");
    By placeOrderBtn = By.xpath("//a[contains(text(),'Place Order')]");

    //TC23
    By deliveryAddress = By.id("address_delivery");
    By billingAddress = By.id("address_invoice");

    //TC14
    public void enterComment(String comment){
        driver.findElement(commentTextArea).sendKeys(comment);
    }

    public void clickPlaceOrder(){
        driver.findElement(placeOrderBtn).click();
    }

    //TC23
    public boolean isDeliveryAddressCorrect(String name) {
        return driver.findElement(deliveryAddress)
                .getText()
                .contains(name);
    }

    public boolean isBillingAddressCorrect(String name) {
        return driver.findElement(billingAddress)
                .getText()
                .contains(name);
    }
}
