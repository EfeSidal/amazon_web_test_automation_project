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

public class CartTest{
    private WebDriver driver;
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
        cartHelper.increaseQuantity(1);
        Assert.assertTrue(cartHelper.isProductInCart("tablet")
        );
    }

    // Silme ve çoklu ürün senaryoları için
// iki ayrı @Test daha yazın.
    @AfterMethod
    public void tearDown() {
// Driver'ı kapat
    }
}