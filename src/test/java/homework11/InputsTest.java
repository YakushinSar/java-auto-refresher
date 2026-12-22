package homework11;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class InputsTest {

    /*
    4. Inputs - Проверить на возможность ввести различные цифровые и нецифровые значения, используя Keys.ARROW_UP И
    Keys.ARROW_DOWN
    Локатор: By.tagName(“input”)
     */
    @Test
    public void checkInputs() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        SoftAssert softAssert = new SoftAssert();

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement element = driver.findElement(By.tagName("input"));
        element.sendKeys("test");
        softAssert.assertEquals(element.getAttribute("value"), "", "буквы вводить нельзя, только числа");

        element.clear();
        element.sendKeys("10");
        softAssert.assertEquals(element.getAttribute("value"), "10");

        element.sendKeys(Keys.ARROW_UP);
        softAssert.assertEquals(element.getAttribute("value"), "11");

        element.sendKeys(Keys.ARROW_DOWN);
        softAssert.assertEquals(element.getAttribute("value"), "10");

        softAssert.assertAll();
        driver.quit();
    }
}
