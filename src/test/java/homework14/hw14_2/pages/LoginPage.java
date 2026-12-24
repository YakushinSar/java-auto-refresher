package homework14.hw14_2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Страница авторизации (LoginPage): ввод логина и пароля, сообщения об ошибках.
 */
public class LoginPage extends BasePage {

    private final By USERNAME_FIELD = By.xpath("//input[@id='user-name']");
    private final By PASSWORD_FIELD = By.xpath("//input[@id='password']");
    private final By LOGIN_BUTTON = By.xpath("//input[@id='login-button']");
    private final By ERROR_MESSAGE = By.xpath("//*[@data-test='error']");

    // Конструктор: получает явное ожидание и драйвер браузера для работы со страницей
    public LoginPage(WebDriverWait wait, WebDriver driver) {
        super(wait, driver);
    }

    // Открывает страницу авторизации по базовому URL
    public void open() {
        driver.get(BASE_URL);
    }

    // Получение текста сообщения об ошибке авторизации
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE)).getText();
    }

    // Авторизация: ввод логина и пароля и нажатие кнопки Login
    public void login(String login, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_FIELD)).sendKeys(login);
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
    }
}
