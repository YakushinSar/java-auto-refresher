package homework14.hw14_2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Страница обзора заказа (CheckoutOverviewPage): проверка заказа и завершение оформления.
 */
public class CheckoutOverviewPage extends BasePage {

    private final By TITLE = By.xpath("//span[@class='title']");
    private final By FINISH_BUTTON = By.id("finish");

    // Конструктор: получает явное ожидание и драйвер браузера для работы со страницей
    public CheckoutOverviewPage(WebDriverWait wait, WebDriver driver) {
        super(wait, driver);
    }

    // Получение заголовка страницы
    public String getTitle() {
        // ждём появления кнопки Finish — уникального элемента страницы обзора заказа
        wait.until(ExpectedConditions.visibilityOfElementLocated(FINISH_BUTTON));
        return driver.findElement(TITLE).getText();
    }

    // Клик по кнопке Finish для завершения заказа
    public void clickFinishButton() {
        wait.until(ExpectedConditions.elementToBeClickable(FINISH_BUTTON)).click();
    }
}
