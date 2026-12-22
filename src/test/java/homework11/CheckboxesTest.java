package homework11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class CheckboxesTest {

    /*
    2. Checkboxes - проверить, что первый чекбокс unchecked, отметить первый чекбокс, проверить что он checked. Проверить,
     что второй чекбокс checked, сделать unheck, проверить, что он unchecked
      Локатор: By.cssSelector("[type=checkbox]”)
     */
    @Test
    public void checkboxes() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        SoftAssert softAssert = new SoftAssert();

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox1 = driver.findElements(By.cssSelector("[type=checkbox]")).get(0);
        softAssert.assertFalse(checkbox1.isSelected());

        checkbox1.click();
        softAssert.assertTrue(checkbox1.isSelected());

        WebElement checkbox2 = driver.findElements(By.cssSelector("[type=checkbox]")).get(1);
        softAssert.assertTrue(checkbox2.isSelected());

        checkbox2.click();
        softAssert.assertFalse(checkbox2.isSelected());

        softAssert.assertAll();
        driver.quit();
    }
}