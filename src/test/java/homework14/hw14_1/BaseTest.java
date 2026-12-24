package homework14.hw14_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class BaseTest {

    WebDriver driver;
    WebDriverWait wait;
    SoftAssert softAssert;

    // перед каждым тестом: создать драйвер, ожидания и soft-ассерты
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        softAssert = new SoftAssert();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    // после каждого теста: проверить все накопленные ошибки и закрыть браузер
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            softAssert.assertAll();
        } finally {
            // браузер закрывается даже при провале проверок
            driver.quit();
        }
    }
}