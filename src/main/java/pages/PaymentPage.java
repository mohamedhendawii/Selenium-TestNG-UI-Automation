package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {

    public WebDriver driver;
    public WebDriverWait wait;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
    }

    //TC14،15
    By nameOnCard = By.name("name_on_card");
    By cardNumber = By.name("card_number");
    By cvc = By.name("cvc");
    By expiryMonth = By.name("expiry_month");
    By expiryYear = By.name("expiry_year");
    By payConfirmBtn = By.id("submit");
    By paymentHeader = By.xpath("//h2[contains(.,'Payment')]");

    //TC24
    By successMessage = By.xpath("//*[contains(text(),'Your order has been placed successfully')]");
    By downloadInvoiceBtn = By.xpath("//a[contains(text(),'Download Invoice')]");
    By continueBtn = By.xpath("//a[contains(text(),'Continue')]");





    //TC14,15
    public void fillPaymentDetails(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameOnCard));

        driver.findElement(nameOnCard).sendKeys("Mohamed");
        driver.findElement(cardNumber).sendKeys("1234123412341234");
        driver.findElement(cvc).sendKeys("123");
        driver.findElement(expiryMonth).sendKeys("12");
        driver.findElement(expiryYear).sendKeys("2027");
    }

    public void clickPay(){
        driver.findElement(payConfirmBtn).click();
    }

    public boolean isPaymentPageVisible(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(paymentHeader));
        return driver.findElement(paymentHeader).isDisplayed();
    }

    public boolean isOrderSuccessVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.urlContains("payment_done"));
    }

    public void clickDownloadInvoice() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(downloadInvoiceBtn)).click();
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }










}
