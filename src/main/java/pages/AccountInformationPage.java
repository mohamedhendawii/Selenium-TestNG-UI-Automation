package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AccountInformationPage extends BasePage{

    //TC1
     By titleMr = By.id("id_gender1");
     By passwordField = By.id("password");

     By dayDropdown = By.id("days");
     By monthDropdown = By.id("months");
     By yearDropdown = By.id("years");

     By newsletterCheckbox = By.id("newsletter");
     By offersCheckbox = By.id("optin");

     By firstName = By.id("first_name");
     By lastName = By.id("last_name");
     By company = By.id("company");
     By address1 = By.id("address1");
     By country = By.id("country");
     By state = By.id("state");
     By city = By.id("city");
     By zipcode = By.id("zipcode");
     By mobile = By.id("mobile_number");

     By createAccountBtn = By.xpath("//button[@data-qa='create-account']");
     By accountCreatedMsg = By.xpath("//h2[@data-qa='account-created']");
     By continueBtn = By.xpath("//a[@data-qa='continue-button']");

    public AccountInformationPage(WebDriver driver) {
        super(driver);
    }

    public void fillAccountInfo() {

        driver.findElement(titleMr).click();
        driver.findElement(passwordField).sendKeys("Test@123");

        new Select(driver.findElement(dayDropdown)).selectByValue("7");
        new Select(driver.findElement(monthDropdown)).selectByValue("4");
        new Select(driver.findElement(yearDropdown)).selectByValue("2000");

        driver.findElement(newsletterCheckbox).click();
        driver.findElement(offersCheckbox).click();

        driver.findElement(firstName).sendKeys("Mohamed");
        driver.findElement(lastName).sendKeys("Hendawy");
        driver.findElement(company).sendKeys("ALFerdos");
        driver.findElement(address1).sendKeys("Villa Qutb");

        new Select(driver.findElement(country)).selectByVisibleText("Canada");

        driver.findElement(state).sendKeys("Cairo");
        driver.findElement(city).sendKeys("6 October");
        driver.findElement(zipcode).sendKeys("12345");
        driver.findElement(mobile).sendKeys("01040404774");
    }

    public void clickCreateAccount() {
        driver.findElement(createAccountBtn).click();
    }

    public boolean isAccountCreatedVisible() {
        return driver.findElement(accountCreatedMsg).isDisplayed();
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }
}
