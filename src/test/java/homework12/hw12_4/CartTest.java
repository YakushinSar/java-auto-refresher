package homework12.hw12_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.HashMap;

public class CartTest {

    /*
    1. Продолжаем в проекте SauceDemo
    2. Создать отдельный Java-класс с тестом, сценарий:
    a. Залогиниться
    b. Добавить товар в корзину
    c. Перейти в корзину
    d. Проверить (assertEquals) стоимость товара и его имя в корзине
    4. Создать Pull Request и добавить ментора в коллабораторы
     */
    @Test
    public void checkAddToCart() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://www.saucedemo.com/");
//      a. Залогиниться
        String username = "standard_user";
        String password = "secret_sauce";

        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@id='login-button']")).click();
//        b. Добавить товар в корзину
        String cartName = driver.findElement(By.xpath("//div[normalize-space()='Sauce Labs Backpack']")).getText();
        String priceBefore = driver.findElement(By.xpath("//div[normalize-space()='$29.99']")).getText();
        driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click();
//        c. Перейти в корзину
        driver.findElement(By.xpath("//*[@class='shopping_cart_link']")).click();
//        d. Проверить (assertEquals) стоимость товара и его имя в корзине
        String cartNameInCart = driver.findElement(By.xpath("//div[@class='inventory_item_name']")).getText();
        String priceInCart = driver.findElement(By.xpath("//div[@class='inventory_item_price']")).getText();

        softAssert.assertEquals(cartNameInCart, cartName);
        softAssert.assertEquals(priceInCart, priceBefore);

        softAssert.assertAll();
        driver.quit();
    }
}
