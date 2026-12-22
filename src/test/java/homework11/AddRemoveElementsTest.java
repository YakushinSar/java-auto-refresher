package homework11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class AddRemoveElementsTest {

    /*
    Автоматизировать тесты для приложения: http://the-internet.herokuapp.com/ Каждая страница - отдельный класс и тест.
     Pull request в GIT и ментор в Reviewers.
1. Add/Remove Elements - добавить 2 элемента, удалить элемент, проверить количество элементов DELETE Локаторы xpath:
 a. By.xpath("//button[text()='Add Element']")
 b. By.xpath("//button[text()='Delete']")
     */
    @Test
    public void addRemoveElements() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();

        int size = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        softAssert.assertEquals(size, 2);

        driver.findElement(By.xpath("//button[text()='Delete']")).click();
        int size1 = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        softAssert.assertEquals(size1, 1);

        softAssert.assertAll();
        driver.quit();
    }
}
