package homework13.pages;

import org.openqa.selenium.WebDriver;

/**
 * Базовый класс страниц (Page Object): хранит WebDriver и общий базовый URL.
 */
public class BasePage {

    /*
    1. Написать чек-лист для приложения https://www.saucedemo.com и разместить его в своем файле README.md в корне проекта
     Руководство по оформлению Markdown файлов 2. Описать как минимум одну дополнительную страницу, используя Page ObjectPattern,
     например, CartPage или CheckoutPage 3. Написать минимум 5 тестов для приложения и создать Pull Request
     */
    WebDriver driver;
    public final String BASE_URL = "https://www.saucedemo.com/";

    // Конструктор: получает драйвер браузера для работы со страницей
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }
}
