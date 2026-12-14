package com.test;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Main {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() throws Exception {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Tüm elementler için tek seferlik 10 saniye bekleme kuralı (her yere wait yazmana gerek kalmaz)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    public void openAmazon() {
        driver.get("https://www.amazon.com.tr");
    }

    public void popupKapama() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.id("sp-cc-rejectall-link")).click();
    }

    public void urunArama() {
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop" + Keys.ENTER);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.xpath("(//*[@class='a-size-base-plus a-spacing-none a-color-base a-text-normal'])[1]")).click();
    }

    public void urunDetaykontrol() {
        driver.findElement(By.id("productTitle"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.id("add-to-cart-button")).click();

    }

    public void urunSepetKontrol() {
        driver.findElement(By.id("nav-cart-count-container")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.xpath("//*[@data-feature-id='proceed-to-checkout-action']")).click();
    }

    public void urlKontrol() {
        ;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        String mevcutUrl = driver.getCurrentUrl();
        System.out.println(mevcutUrl);
        assertTrue(
                mevcutUrl.contains("/ap/signin"));

    }

    @Test
    public void amazonTest() {
        openAmazon();
        popupKapama();
        urunArama();
        urunDetaykontrol();
        urunSepetKontrol();
        urlKontrol();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Test bitince tarayıcıyı tamamen kapatır
        }
    }
}
