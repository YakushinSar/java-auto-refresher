package homework14.hw14_2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Страница ввода данных покупателя (CheckoutInfoPage): форма, ошибки и переход к обзору заказа.
 */
public class CheckoutInfoPage extends BasePage {

    private final By FIRSTNAME_FIELD = By.name("firstName");
    private final By LASTNAME_FIELD = By.name("lastName");
    private final By POSTAL_CODE = By.name("postalCode");
    private final By CONTINUE_BUTTON = By.name("continue");
    private final By TITLE = By.xpath("//span[@class='title']");
    private final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    // Конструктор: получает явное ожидание и драйвер браузера для работы со страницей
    public CheckoutInfoPage(WebDriverWait wait, WebDriver driver) {
        super(wait, driver);
    }

    // Заполнение полей First Name, Last Name и Zip/Postal Code
    public void addData(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRSTNAME_FIELD)).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(LASTNAME_FIELD)).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(POSTAL_CODE)).sendKeys(postalCode);
    }

    // Получение заголовка страницы
    public String getTitle() {
        // ждём появления поля формы — уникального элемента страницы ввода данных
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRSTNAME_FIELD));
        return driver.findElement(TITLE).getText();
    }

    // Проверка: отображаются все поля формы
    public boolean areAllFieldsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(FIRSTNAME_FIELD)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(LASTNAME_FIELD)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(POSTAL_CODE)).isDisplayed();
    }

    // Получение текста сообщения об ошибке валидации
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE)).getText();
    }

    // Клик по кнопке Continue для перехода к следующему шагу
    public void clickContinueButton() {
        wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_BUTTON)).click();
    }
}
