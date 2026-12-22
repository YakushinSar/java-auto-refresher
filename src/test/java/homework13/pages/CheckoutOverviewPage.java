package homework13.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница обзора заказа (CheckoutOverviewPage): проверка заказа и завершение оформления.
 */
public class CheckoutOverviewPage extends BasePage {

    private final By TITLE = By.xpath("//span[@class='title']");
    private final By FINISH_BUTTON = By.id("finish");

    // Конструктор: получает драйвер браузера для работы со страницей
    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    // Получение заголовка страницы
    public String getTitle() {
        return driver.findElement(TITLE).getText();
    }

    // Клик по кнопке Finish для завершения заказа
    public void clickFinishButton() {
        driver.findElement(FINISH_BUTTON).click();
    }
}
