package homework12.hw12_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class DropdownTest {

    /*
    3. Dropdown - Взять все элементы дроп-дауна и проверить их наличие. Выбрать первый, проверить, что он выбран, выбрать
     второй, проверить, что он выбран
     Локатор: By.id(“dropdown”)
     */
    @Test
    public void checkDropdown() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        SoftAssert softAssert = new SoftAssert();

        driver.get("https://the-internet.herokuapp.com/dropdown");

        Select select = new Select(driver.findElement(By.id("dropdown")));
        List<WebElement> webElementOptions = select.getOptions();
        softAssert.assertEquals(webElementOptions.size(), 3, "все 3 опции должны присутствовать");

        select.selectByIndex(1);
        softAssert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1");

        select.selectByIndex(2);
        softAssert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2");

        softAssert.assertAll();
        driver.quit();
    }
}
