package homework14.hw14_2.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Базовый класс страниц (Page Object): хранит WebDriver, явное ожидание и общий базовый URL.
 */
public class BasePage {

    /*
 Добавить явные ожидания
  */
    public final String BASE_URL = "https://www.saucedemo.com/";
    WebDriver driver;
    WebDriverWait wait;

    // Конструктор: получает явное ожидание и драйвер браузера для работы со страницей
    public BasePage(WebDriverWait wait, WebDriver driver) {
        this.wait = wait;
        this.driver = driver;
    }
}
