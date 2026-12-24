package homework14.hw14_2.tests;

import homework14.hw14_2.pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.HashMap;

/**
 * Базовый класс тестов: настройка браузера и инициализация страниц перед каждым тестом,
 * закрытие браузера после теста.
 */
public class BaseTest {

    WebDriver driver;
    WebDriverWait wait;
    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutInfoPage checkoutInfoPage;
    CheckoutOverviewPage checkoutOverviewPage;
    CheckoutCompletePage checkoutCompletePage;

    // Предусловие: запуск ChromeDriver с настройками и создание объектов страниц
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
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage = new LoginPage(wait, driver);
        productsPage = new ProductsPage(wait, driver);
        cartPage = new CartPage(wait, driver);
        checkoutInfoPage = new CheckoutInfoPage(wait, driver);
        checkoutOverviewPage = new CheckoutOverviewPage(wait, driver);
        checkoutCompletePage = new CheckoutCompletePage(wait, driver);
    }

    // Постусловие: закрытие браузера после каждого теста
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }
}
