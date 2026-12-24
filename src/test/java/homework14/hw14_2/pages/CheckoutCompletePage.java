package homework14.hw14_2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Страница завершения заказа (CheckoutCompletePage): сообщение об успехе и возврат в каталог.
 */
public class CheckoutCompletePage extends BasePage {

    private final By TITLE = By.xpath("//span[@class='title']");
    private final By BACKHOME_BUTTON = By.id("back-to-products");
    private final By SUCCESS_MESSAGE = By.className("complete-header");

    // Конструктор: получает явное ожидание и драйвер браузера для работы со страницей
    public CheckoutCompletePage(WebDriverWait wait, WebDriver driver) {
        super(wait, driver);
    }

    // Получение заголовка страницы
    public String getTitle() {
        // ждём появления кнопки Back Home — уникального элемента страницы завершения заказа
        wait.until(ExpectedConditions.visibilityOfElementLocated(BACKHOME_BUTTON));
        return driver.findElement(TITLE).getText();
    }

    // Клик по кнопке Back Home для возврата в каталог
    public void clickBackHomeButton() {
        wait.until(ExpectedConditions.elementToBeClickable(BACKHOME_BUTTON)).click();
    }

    // Получение текста сообщения об успешном заказе
    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_MESSAGE)).getText();
    }
}
