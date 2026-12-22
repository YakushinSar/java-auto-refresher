package homework13.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Страница каталога товаров (ProductsPage): список товаров, сортировка, корзина.
 */
public class ProductsPage extends BasePage {

    private final By TITLE = By.cssSelector("[data-test=title]");
    private final By PRODUCT_LIST = By.xpath("//div[@class='inventory_item']");
    private final By CART_BADGE = By.className("shopping_cart_badge");
    private final By SORT_DROPDOWN = By.className("product_sort_container");
    private final By SHOPPING_CART_LINK = By.className("shopping_cart_link");
    private final By PRODUCT_ITEM_NAME = By.xpath(".//div[@data-test='inventory-item-name']");
    private final By PRODUCT_ITEM_PRICE = By.xpath(".//div[@data-test='inventory-item-price']");
    private final By ADD_TO_CART_ITEM_BUTTON = By.xpath(".//button[starts-with(@id,'add-to-cart-')]");

    // Конструктор: получает драйвер браузера для работы со страницей
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    // Получение заголовка страницы
    public String getTitle() {
        return driver.findElement(TITLE).getText();
    }

    // Открывает страницу каталога по прямому URL
    public void open() {
        driver.get(BASE_URL + "inventory.html");
    }

    // Проверка: список товаров отображается на странице
    public boolean isProductsListDisplayed() {
        return driver.findElement(PRODUCT_LIST).isDisplayed();
    }

    // Получение количества товаров в каталоге
    public int getProductsListSize() {
        return driver.findElements(PRODUCT_LIST).size();
    }

    // Получение количества товаров в корзине (счётчик на иконке корзины)
    public int getCartItemCount() {
        List<WebElement> badges = driver.findElements(CART_BADGE);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText());
    }

    // Сортировка товаров по имени A → Z
    public void sortProductsByNameAZ() {
        Select sortSelect = new Select(driver.findElement(SORT_DROPDOWN));
        sortSelect.selectByValue("az");
    }

    // Сортировка товаров по имени Z → A
    public void sortProductsByNameZA() {
        Select sortSelect = new Select(driver.findElement(SORT_DROPDOWN));
        sortSelect.selectByValue("za");
    }

    // Получение названия первого товара в списке
    public String getFirstProductName() {
        return getProductName(0);
    }

    // Получение цены первого товара в списке
    public String getFirstProductPrice() {
        return getProductPrice(0);
    }

    // Клик по иконке корзины для перехода в корзину
    public void clickCartBadge() {
        driver.findElement(SHOPPING_CART_LINK).click();
    }

    // Получение названия товара по индексу в списке карточек
    public String getProductName(int index) {
        WebElement item = driver.findElements(PRODUCT_LIST).get(index);
        return item.findElement(PRODUCT_ITEM_NAME).getText();
    }

    // Получение цены товара по индексу в списке карточек
    public String getProductPrice(int index) {
        WebElement item = driver.findElements(PRODUCT_LIST).get(index);
        return item.findElement(PRODUCT_ITEM_PRICE).getText();
    }

    // Добавление товара в корзину по индексу в списке карточек
    public void addProductToCartByIndex(int index) {
        WebElement item = driver.findElements(PRODUCT_LIST).get(index);
        item.findElement(ADD_TO_CART_ITEM_BUTTON).click();
    }
}
