package homework13.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница завершения заказа (CheckoutCompletePage): сообщение об успехе и возврат в каталог.
 */
public class CheckoutCompletePage extends BasePage {

    private final By TITLE = By.xpath("//span[@class='title']");
    private final By BACKHOME_BUTTON = By.id("back-to-products");
    private final By SUCCESS_MESSAGE = By.className("complete-header");

    // Конструктор: получает драйвер браузера для работы со страницей
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    // Получение заголовка страницы
    public String getTitle() {
        return driver.findElement(TITLE).getText();
    }

    // Клик по кнопке Back Home для возврата в каталог
    public void clickBackHomeButton() {
        driver.findElement(BACKHOME_BUTTON).click();
    }

    // Получение текста сообщения об успешном заказе
    public String getSuccessMessage() {
        return driver.findElement(SUCCESS_MESSAGE).getText();
    }
}
