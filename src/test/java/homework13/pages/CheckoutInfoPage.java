package homework13.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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

    // Конструктор: получает драйвер браузера для работы со страницей
    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    // Заполнение полей First Name, Last Name и Zip/Postal Code
    public void addData(String firstName, String lastName, String postalCode) {
        driver.findElement(FIRSTNAME_FIELD).sendKeys(firstName);
        driver.findElement(LASTNAME_FIELD).sendKeys(lastName);
        driver.findElement(POSTAL_CODE).sendKeys(postalCode);
    }

    // Получение заголовка страницы
    public String getTitle() {
        return driver.findElement(TITLE).getText();
    }

    // Проверка: отображаются все поля формы
    public boolean areAllFieldsDisplayed() {
        return driver.findElement(FIRSTNAME_FIELD).isDisplayed()
                && driver.findElement(LASTNAME_FIELD).isDisplayed()
                && driver.findElement(POSTAL_CODE).isDisplayed();
    }

    // Получение текста сообщения об ошибке валидации
    public String getErrorMessage() {
        return driver.findElement(ERROR_MESSAGE).getText();
    }

    // Клик по кнопке Continue для перехода к следующему шагу
    public void clickContinueButton() {
        driver.findElement(CONTINUE_BUTTON).click();
    }
}
