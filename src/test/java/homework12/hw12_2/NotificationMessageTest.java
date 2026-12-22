package homework12.hw12_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class NotificationMessageTest {

    /*
    8. * Notification Messages - кликнуть на кнопку, дождаться появления нотификации, проверить соответствие текста ожиданиям
     */
    @Test
    public void checkNotificationMessage() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/notification_message_rendered");
        driver.findElement(By.linkText("Click here")).click();

        String notification = driver.findElement(By.id("flash")).getText();
        // Частичное совпадение с ИЛИ: contains — подстрока (в #flash есть "×"), || — хватит одного из двух вариантов.
        Assert.assertTrue(notification.contains("Action successful") || notification.contains("Action unsuccesful, please try again"));

        driver.quit();
    }
}
