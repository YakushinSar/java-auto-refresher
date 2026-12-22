package lesson13.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    /*
    1. Описываем в классе элементы с которыми мы взаимодействуем
    2. Описываем методы взаимодействия с этими элементами
    */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // private для того чтобы элементы описанные на странице были доступны для вызова на данной странице, на других - не видимы
    private final By USERNAME_FIELD = By.xpath("//*[@data-test='username']");
    private final By PASSWORD_FIELD = By.xpath("//*[@data-test='password']");
    private final By LOGIN_BUTTON = By.xpath("//*[@data-test='login-button']");
    private final By ERROR_MESSAGE = By.xpath("//*[@data-test='error']");

    // методы для работы на странице
    public void open() {
        driver.get(BASE_URL);
    }

    // авторизация
    public void login(String user, String password) {
        driver.findElement(USERNAME_FIELD).sendKeys(user);
        driver.findElement(PASSWORD_FIELD).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
    }

    // получение ошибки неуспешной авторизации
    public String getErrorMessage() {
        return driver.findElement(ERROR_MESSAGE).getText();
    }
}
