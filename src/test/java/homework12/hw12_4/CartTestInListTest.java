package homework12.hw12_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class CartTestInListTest {

    /*
    1. Продолжаем в проекте SauceDemo
    2. Создать отдельный Java-класс с тестом, сценарий:
    a. Залогиниться
    b. Добавить товар в корзину, через список элементов
    c. Перейти в корзину
    d. Проверить (assertEquals) стоимость товара и его имя в корзине
    4. Создать Pull Request и добавить ментора в коллабораторы
     */
    @Test
    public void checkAddToCartInList() {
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
// список карточек-родителей (по 1 на товар)
        List<WebElement> items = driver.findElements(By.xpath("//div[@class='inventory_item']"));
        WebElement item = items.get(3);
// ищем внутри выбранной карточки, data-test стабильнее динамического класса
        String expectedName = item.findElement(By.xpath(".//div[@data-test='inventory-item-name']")).getText();
        String expectedPrice = item.findElement(By.xpath(".//div[@data-test='inventory-item-price']")).getText();
        item.findElement(By.xpath(".//button[starts-with(@id,'add-to-cart-')]")).click();
//        c. Перейти в корзину
        driver.findElement(By.className("shopping_cart_link")).click();
//        d. Проверить (assertEquals) стоимость товара и его имя в корзине
// карточка товара в корзине
        List<WebElement> cartItems = driver.findElements(By.xpath("//div[@class='cart_item']"));
        WebElement cartItem = cartItems.get(0);

        String actualName = cartItem.findElement(By.xpath(".//div[@data-test='inventory-item-name']")).getText();
        String actualPrice = cartItem.findElement(By.xpath(".//div[@data-test='inventory-item-price']")).getText();
// сравниваем имя и цену выбранного товара с корзиной
        softAssert.assertEquals(actualName, expectedName);
        softAssert.assertEquals(actualPrice, expectedPrice);

        softAssert.assertAll();
        driver.quit();
    }
}
