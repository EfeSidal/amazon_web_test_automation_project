package com.test;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartHelper {
    private WebDriver driver;

    private WebDriverWait wait;

    public CartHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    }

    public void acceptCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("sp-cc-rejectall-link"))).click();
        }
        catch (Exception e) {
            System.out.println("Çerez kapanmadı, sebep: " + e.getMessage());
        }
    }

    public void searchProduct(String name) {
        By searchBox =(By.id("twotabsearchtextbox"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(name);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }

    public void addProductToCart() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.className("a-button-input")).click();




    }

    public void openCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement cartLink = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("nav-cart"))
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", cartLink
        );
        wait.until(ExpectedConditions.elementToBeClickable(cartLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartLink);
    }

    public void increaseQuantity(int count) {
// Adedi güncelle
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // '+' butonunun locator'ını Inspect'ten aldığın gerçek değerle değiştir
        By plusButtonLocator = By.xpath("//span[@class='a-icon a-icon-small-add']");

        for (int i = 0; i < count; i++) {
            WebElement plusBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(plusButtonLocator)
            );
            plusBtn.click();
        }

    }

    public void removeProduct() {

            By deleteButton = By.xpath("//*[@data-feature-id='item-delete-button']");

            WebElement deleteBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(deleteButton)
            );
            deleteBtn.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(deleteButton));



    }

    public boolean isProductInCart(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> titles = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//span[@class='a-truncate-cut']")
                )
        );

        for (WebElement title : titles) {
            if (title.getText().toLowerCase().contains(name.toLowerCase())) {
                return true;
            }
        }

        return false;
    }
}