package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;


    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void closeAdIfPresent() {

        try {
            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));

            for (WebElement frame : iframes) {

                driver.switchTo().frame(frame);

                List<WebElement> closeButtons =
                        driver.findElements(By.xpath("//*[contains(@id,'dismiss') or contains(@id,'close')]"));

                if (!closeButtons.isEmpty()) {
                    closeButtons.get(0).click();
                    driver.switchTo().defaultContent();
                    return;
                }

                driver.switchTo().defaultContent();
            }

        } catch (Exception e) {
            driver.switchTo().defaultContent();
        }
    }
}
