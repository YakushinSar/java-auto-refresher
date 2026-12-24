package lesson14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.assertEquals;

public class ElementNotPresentTest {

    /*
    Как проверить, что элемента нет на странице?
     */
    @Test
    public void elementIsAbsentOnPage() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
//        нажать на кнопку Remove около чекбокса
        driver.findElement(By.xpath("//*[text() = 'Remove']")).click();
//        дождаться надписи “It’s gone”
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));

// Начинаем проверку: Уменьшаем таймаут ожидания
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
// Проверяем, что коллекция элементов пуста и это значит что элемента на странице нет
        int numberOfElements = driver.findElements(By.id("checkbox")).size();
        assertEquals(numberOfElements, 0, "Элемент присутствует на странице");
// Возвращаем таймаут обратно как было
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.quit();
    }
}
