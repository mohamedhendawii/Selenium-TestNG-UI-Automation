package pages;

import com.sun.source.tree.AssertTree;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;


    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));
        actions = new Actions(driver);
    }

      By allProductsTitle = By.xpath("//h2[contains(text(),'All Products')]");
      By productsList = By.xpath("//div[@class='features_items']");
      By firstViewProduct = By.xpath("(//a[contains(text(),'View Product')])[1]");

     //TC9
      By searchInput = By.id("search_product");
      By searchButton = By.id("submit_search");
      By searchedProductsTitle = By.xpath("//h2[text()='Searched Products']");
      By searchedProductsList = By.cssSelector(".features_items .product-image-wrapper");

     //TC12
      By viewCartBtn = By.xpath("//a[@href='/view_cart']");
      By firstProduct = By.xpath("(//div[@class='product-image-wrapper'])[1]");
      By secondProduct = By.xpath("(//div[@class='product-image-wrapper'])[2]");
      By firstAddToCart = By.cssSelector("a[data-product-id='1']");
      By secondAddToCart = By.cssSelector("a[data-product-id='2']");

    //TC19
      By brandsSidebar = By.xpath("//div[@class='brands_products']");
      By firstBrand = By.xpath("(//div[@class='brands-name']//a)[1]");
      By secondBrand = By.xpath("(//div[@class='brands-name']//a)[2]");
      By brandTitle = By.xpath("//h2[@class='title text-center']");

    //TC21
      By writeReviewTitle = By.xpath("//a[contains(text(),'Write Your Review')]");
      By nameInput = By.id("name");
      By emailInput = By.id("email");
      By reviewTextArea = By.id("review");
      By submitReviewBtn = By.id("button-review");
      By successMessage = By.xpath("//span[contains(text(),'Thank you for your review.')]");


    //TC8
    public boolean isAllProductsPageVisible() {
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.navigate().to("https://automationexercise.com/products");
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsTitle));
        return driver.findElement(allProductsTitle).isDisplayed();
    }

    public boolean isProductsListVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productsList));
        return driver.findElement(productsList).isDisplayed();
    }

    public void clickFirstViewProduct(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(firstViewProduct)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
    }

    //TC9
    public void searchProduct(String productName) {
        driver.findElement(searchInput).sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    public boolean isSearchedProductsVisible() {
        return driver.findElement(searchedProductsTitle).isDisplayed();
    }

    public boolean isSearchResultsVisible() {
        return driver.findElements(searchedProductsList).size() > 0;
    }

    //TC12
    public void hoverAndAddFirstProduct() {

        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(firstProduct)).perform();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(firstAddToCart)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", addBtn);
    }

    public void hoverAndAddSecondProduct() {

        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(secondProduct)).perform();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(secondAddToCart)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", addBtn);
    }

    public void clickContinueShopping() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Continue Shopping']")
                )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", continueBtn);
    }

    public void clickViewCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(viewCartBtn)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    //TC19
    public boolean areBrandsVisible() {
        return driver.findElement(brandsSidebar).isDisplayed();
    }

    public void clickFirstBrand() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement brand = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@class='brands-name']//a[1]")
                )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", brand);
        js.executeScript("arguments[0].click();", brand);
    }

    public void clickSecondBrand() {
        driver.findElement(secondBrand).click();
    }

    public String getBrandTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(brandTitle));
        return driver.findElement(brandTitle).getText();
    }

    public boolean areProductsVisible() {
        return driver.findElement(productsList).isDisplayed();
    }

    public boolean isAllProductsVisible() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            WebElement title = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(allProductsTitle)
            );

            return title.getText().toLowerCase().contains("all products");

        } catch (Exception e) {
            return false;
        }
    }

    public void addAllSearchedProductsToCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> addButtons =
                driver.findElements(By.xpath("//a[contains(@class,'add-to-cart')]"));

        for (int i = 0; i < addButtons.size(); i++) {

            addButtons =
                    driver.findElements(By.xpath("//a[contains(@class,'add-to-cart')]"));

            WebElement button = addButtons.get(i);

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", button);

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", button);

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//button[text()='Continue Shopping']"))).click();
        }
    }

    //TC21
    public boolean isWriteReviewVisible() {
        return driver.findElement(writeReviewTitle).isDisplayed();
    }

    public void submitReview(String name, String email, String review) {

        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(reviewTextArea).sendKeys(review);
        driver.findElement(submitReviewBtn).click();
    }

    public boolean isReviewSuccessMessageVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        return driver.findElement(successMessage).isDisplayed();
    }
}



