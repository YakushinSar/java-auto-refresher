package lesson13.tests;

import lesson13.pages.LoginPage;
import lesson13.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;

public class BaseTest {

    //    объявляем драйвер и страницы
    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    //    работает перед каждым тестовым методом
    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        //    инициализируем экземпляр драйвера и страниц с драйвером
        driver = new ChromeDriver(options);
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }

    //    Выполнить после каждого теста, alwaysRun = true это выполнить ДАЖЕ если тест упал/пропущен
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }
}
