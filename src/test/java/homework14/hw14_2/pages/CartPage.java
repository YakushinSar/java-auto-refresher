package homework14.hw14_2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

/**
 * Страница корзины (CartPage): товары, удаление, возврат в каталог и переход к оформлению заказа.
 */
public class CartPage extends BasePage {

    private final By CART_ITEMS = By.className("cart_item");
    private final By REMOVE_BUTTON = By.xpath("//button[text()='Remove']");
    private final By CONTINUE_SHOPPING_BUTTON = By.id("continue-shopping");
    private final By CHECKOUT_BUTTON = By.id("checkout");
    private final By CART_ITEM_NAME = By.xpath(".//div[@data-test='inventory-item-name']");
    private final By CART_ITEM_PRICE = By.xpath(".//div[@data-test='inventory-item-price']");

    // Конструктор: получает явное ожидание и драйвер браузера для работы со страницей
    public CartPage(WebDriverWait wait, WebDriver driver) {
        super(wait, driver);
    }

    // Открывает страницу корзины по прямому URL
    public void openPage() {
        driver.get(BASE_URL + "cart.html");
    }

    // Проверка: в корзине есть хотя бы один товар
    public boolean isCartNotEmpty() {
        // ждём загрузки страницы корзины (кнопка Continue Shopping)
        wait.until(ExpectedConditions.visibilityOfElementLocated(CONTINUE_SHOPPING_BUTTON));
        List<WebElement> items = driver.findElements(CART_ITEMS);
        return !items.isEmpty();
    }

    // Удаление первого товара из корзины
    public void removeFirstItem() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CONTINUE_SHOPPING_BUTTON));
        int countBefore = driver.findElements(CART_ITEMS).size();
        wait.until(ExpectedConditions.elementToBeClickable(REMOVE_BUTTON)).click();
        // ждём, пока количество товаров в корзине уменьшится
        wait.until(d -> driver.findElements(CART_ITEMS).size() < countBefore);
    }

    // Получение количества товаров в корзине
    public int getCartItemsCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CONTINUE_SHOPPING_BUTTON));
        return driver.findElements(CART_ITEMS).size();
    }

    // Получение цены первого товара в корзине
    public String getFirstItemPriceInCart() {
        return getItemPrice(0);
    }

    // Проверка: цена первого товара в корзине совпадает с ценой в каталоге
    public boolean isPriceMatchesCatalog(String expectedPrice) {
        String actualPrice = getFirstItemPriceInCart();
        return actualPrice.equals(expectedPrice);
    }

    // Переход назад в каталог по кнопке Continue Shopping
    public void backToCatalog() {
        wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_SHOPPING_BUTTON)).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

    // Проверка: открыта страница каталога товаров (inventory.html)
    public boolean isOnProductsPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    // Клик по кнопке Checkout для перехода к оформлению заказа
    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(CHECKOUT_BUTTON)).click();
    }

    // Получение названия товара в корзине по индексу
    public String getItemName(int index) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CONTINUE_SHOPPING_BUTTON));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(CART_ITEMS, index));
        WebElement item = wait.until(ExpectedConditions.visibilityOf(driver.findElements(CART_ITEMS).get(index)));
        return item.findElement(CART_ITEM_NAME).getText();
    }

    // Получение цены товара в корзине по индексу
    public String getItemPrice(int index) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CONTINUE_SHOPPING_BUTTON));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(CART_ITEMS, index));
        WebElement item = wait.until(ExpectedConditions.visibilityOf(driver.findElements(CART_ITEMS).get(index)));
        return item.findElement(CART_ITEM_PRICE).getText();
    }
}
