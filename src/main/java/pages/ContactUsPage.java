package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactUsPage {

     WebDriver driver;

     public ContactUsPage(WebDriver driver) {
        this.driver = driver;
    }

     By getInTouchText = By.xpath("//h2[contains(text(),'Get In Touch')]");
     By nameField = By.name("name");
     By emailField = By.name("email");
     By subjectField = By.name("subject");
     By messageField = By.id("message");
     By uploadFile = By.name("upload_file");
     By submitButton = By.name("submit");
     By successMessage = By.xpath("//div[contains(text(),'Success!')]");
     By homeButton = By.xpath("//span[contains(text(),'Home')]");


    public boolean isGetInTouchVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(getInTouchText));
        return driver.findElement(getInTouchText).isDisplayed();
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(subjectField).sendKeys(subject);
        driver.findElement(messageField).sendKeys(message);
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadFile).sendKeys(filePath);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    public boolean isSuccessMessageVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        return driver.findElement(successMessage).isDisplayed();
    }

    public void clickHome() {
        driver.findElement(homeButton).click();
    }
}


