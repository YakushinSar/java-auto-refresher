package homework11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TyposTest {

    /*
    Typos - Проверить соответствие параграфа орфографии при обновлении страницы. Обновить 10 раз и проверить соответствие
     Локатор: By.xpath("//p[2]"
     */
    @Test
    public void checkTypos() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/typos");
        String expectedText = "Sometimes you'll see a typo, other times you won't.";
        for (int i = 1; i <= 10; i++) {
            driver.navigate().refresh();
            String actualText = driver.findElement(By.xpath("//p[2]")).getText();
            softAssert.assertEquals(actualText, expectedText, "Опечатка на попытке - " + i);
        }

        softAssert.assertAll();
        driver.quit();
    }
}
