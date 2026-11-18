package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignupLoginPage extends BasePage {

    //TC1
     By nameField = By.name("name");
     By emailField = By.xpath("//input[@data-qa='signup-email']");
     By signupBtn = By.xpath("//button[@data-qa='signup-button']");

    //TC2
     By loginEmailField = By.xpath("//input[@data-qa='login-email']");
     By loginPasswordField = By.xpath("//input[@data-qa='login-password']");
     By loginBtn = By.xpath("//button[@data-qa='login-button']");
     By loginText = By.xpath("//h2[contains(text(),'Login to your account')]");

    //TC3
     By loginErrorMsg = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    //TC5
     By newUserSignupText = By.xpath("//h2[contains(text(),'New User Signup!')]");
     By emailExistsError = By.xpath("//p[contains(text(),'Email Address already exist!')]");

     //TC16
     By loginEmail = By.xpath("//input[@data-qa='login-email']");
     By loginPassword = By.xpath("//input[@data-qa='login-password']");
     By loginButton = By.xpath("//button[@data-qa='login-button']");




    //TC1
    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickSignup() {
        driver.findElement(signupBtn).click();
    }


    //TC2
    public boolean isLoginTextVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginText)).isDisplayed();
    }

    public void enterLoginEmail(String email) {
        driver.findElement(loginEmailField).sendKeys(email);
    }

    public void enterLoginPassword(String password) {
        driver.findElement(loginPasswordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    //TC3
    public boolean isLoginErrorVisible() {
        return driver.findElement(loginErrorMsg).isDisplayed();
    }

    //TC5
    public boolean isEmailAlreadyExistErrorVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailExistsError));
        return driver.findElement(emailExistsError).isDisplayed();
    }
    public boolean isNewUserSignupVisible() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(newUserSignupText));

        return driver.findElement(newUserSignupText).isDisplayed();
    }
    public void login(String email, String password) {
        driver.findElement(loginEmail).sendKeys(email);
        driver.findElement(loginPassword).sendKeys(password);
        driver.findElement(loginButton).click();
    }
}
