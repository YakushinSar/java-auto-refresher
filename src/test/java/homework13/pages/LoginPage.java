package homework13.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница авторизации (LoginPage): ввод логина и пароля, сообщения об ошибках.
 */
public class LoginPage extends BasePage {

    private final By USERNAME_FIELD = By.xpath("//input[@id='user-name']");
    private final By PASSWORD_FIELD = By.xpath("//input[@id='password']");
    private final By LOGIN_BUTTON = By.xpath("//input[@id='login-button']");
    private final By ERROR_MESSAGE = By.xpath("//*[@data-test='error']");

    // Конструктор: получает драйвер браузера для работы со страницей
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Открывает страницу авторизации по базовому URL
    public void open() {
        driver.get(BASE_URL);
    }

    // Получение текста сообщения об ошибке авторизации
    public String getErrorMessage() {
        return driver.findElement(ERROR_MESSAGE).getText();
    }

    // Авторизация: ввод логина и пароля и нажатие кнопки Login
    public void login(String login, String password) {
        driver.findElement(USERNAME_FIELD).sendKeys(login);
        driver.findElement(PASSWORD_FIELD).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
    }
}
