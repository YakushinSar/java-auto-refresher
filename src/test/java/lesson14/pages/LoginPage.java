package lesson14.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By USERNAME_FIELD = By.xpath("//*[@data-test='username']");
    private final By PASSWORD_FIELD = By.xpath("//*[@data-test='password']");
    private final By LOGIN_BUTTON = By.xpath("//*[@data-test='login-button']");
    private final By ERROR_MESSAGE = By.xpath("//*[@data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL);
    }

    //    использование явного ожидания (WebDriverWait) на загрузку страницы
    public void isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
        // wait.until(ExpectedConditions.visibilityOf(driver.findElement(LOGIN_BUTTON))); это одно и тоже, отличие в том что принимает в себя вебэлемент
    }

    public void login(String user, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_FIELD)).sendKeys(user);
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD)).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
//      ожидание состояние нужного атрибута (class) кнопки LOGIN_BUTTON, что она стала активной , например (active)
//        wait.until(ExpectedConditions.attributeContains(LOGIN_BUTTON, "class", "active"));
    }

    public String getErrorMessage() {
        return driver.findElement(ERROR_MESSAGE).getText();
    }
}
