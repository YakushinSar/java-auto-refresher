package lesson14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class DynamicControlsTest {

    /*
b. Dynamic Controls - нажать на кнопку Remove около чекбокса
 - дождаться надписи “It’s gone”
 - проверить, что чекбокса нет
 - найти инпут - проверить, что он disabled
 - нажать на кнопку - дождаться надписи “It's enabled!”
 - проверить, что инпут enabled
     */
    @Test
    public void checkDynamicControls() {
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
//        проверить, что чекбокса нет
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("checkbox")));

        driver.quit();
    }
}
