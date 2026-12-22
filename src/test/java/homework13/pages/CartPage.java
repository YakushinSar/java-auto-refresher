package homework13.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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

    // Конструктор: получает драйвер браузера для работы со страницей
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Открывает страницу корзины по прямому URL
    public void openPage() {
        driver.get(BASE_URL + "cart.html");
    }

    // Проверка: в корзине есть хотя бы один товар
    public boolean isCartNotEmpty() {
        List<WebElement> items = driver.findElements(CART_ITEMS);
        return !items.isEmpty();
    }

    // Удаление первого товара из корзины
    public void removeFirstItem() {
        driver.findElement(REMOVE_BUTTON).click();
    }

    // Получение количества товаров в корзине
    public int getCartItemsCount() {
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
        driver.findElement(CONTINUE_SHOPPING_BUTTON).click();
    }

    // Проверка: открыта страница каталога товаров (inventory.html)
    public boolean isOnProductsPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    // Клик по кнопке Checkout для перехода к оформлению заказа
    public void clickCheckoutButton() {
        driver.findElement(CHECKOUT_BUTTON).click();
    }

    // Получение названия товара в корзине по индексу
    public String getItemName(int index) {
        WebElement item = driver.findElements(CART_ITEMS).get(index);
        return item.findElement(CART_ITEM_NAME).getText();
    }

    // Получение цены товара в корзине по индексу
    public String getItemPrice(int index) {
        WebElement item = driver.findElements(CART_ITEMS).get(index);
        return item.findElement(CART_ITEM_PRICE).getText();
    }
}
