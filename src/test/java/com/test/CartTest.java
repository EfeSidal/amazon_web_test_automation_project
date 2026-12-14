package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

public class CartTest {
    public WebDriver driver;
    private CartHelper cartHelper;

    @BeforeMethod
    public void setUp() {
// Driver'ı başlat
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        options.setExperimentalOption("prefs", prefs);

        this.driver = new ChromeDriver(options);
        driver.get("https://www.amazon.com.tr");
        cartHelper = new CartHelper(driver);
        cartHelper.acceptCookies();

    }

    @Test
    public void addProductToCartTest() {
        cartHelper.searchProduct("tablet");
        cartHelper.addProductToCart();
        cartHelper.openCart();
        Assert.assertTrue(cartHelper.isProductInCart("tablet")
        );
    }


    @Test
    public void removeProductTest() {

        cartHelper.searchProduct("tablet");
        cartHelper.addProductToCart();
        cartHelper.openCart();
        Assert.assertTrue(cartHelper.isProductInCart("tablet"));
        cartHelper.removeProduct();

    }

    @Test
    public void increaseQuantityTest() {

        cartHelper.searchProduct("tablet");
        cartHelper.addProductToCart();
        cartHelper.openCart();
        cartHelper.increaseQuantity(1);
        Assert.assertTrue(cartHelper.isProductInCart("tablet"));

    }

    @Test
    public void multipleProductTest() {

        cartHelper.searchProduct("tablet");
        cartHelper.addProductToCart();
        cartHelper.searchProduct("klavye");
        cartHelper.addProductToCart();
        cartHelper.openCart();
        Assert.assertTrue(cartHelper.isProductInCart("tablet"));
        Assert.assertTrue(cartHelper.isProductInCart("klavye"));


    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
// Driver'ı kapat
    }
}