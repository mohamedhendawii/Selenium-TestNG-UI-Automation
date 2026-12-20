import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.List;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-features=VizDisplayCompositor");
        options.addArguments("--start-maximized");

        ChromeDriver chrome = new ChromeDriver(options);
        driver = chrome;
        // One fresh session per test. Filter third-party ads before the first navigation.
        var adUrls = java.util.List.of(
                "*://*.googlesyndication.com/*",
                "*://*.doubleclick.net/*",
                "*://*.googletagservices.com/*",
                "*://*.googleadservices.com/*");
        chrome.executeCdpCommand("Network.enable", java.util.Map.of());
        chrome.executeCdpCommand("Network.setBlockedURLs", java.util.Map.of("urls", adUrls));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://automationexercise.com/");
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.navigate().to("https://automationexercise.com/");
        }
    }
    public void removeAds() {
        List<WebElement> ads = driver.findElements(By.cssSelector("iframe[id^='aswift']"));
        for (WebElement ad : ads) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].remove();", ad);
        }

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
