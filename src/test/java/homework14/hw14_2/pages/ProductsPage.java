package homework14.hw14_2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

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
    private final By PRODUCT_ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
    private final By ADD_TO_CART_ITEM_BUTTON = By.xpath(".//button[starts-with(@id,'add-to-cart-')]");

    // Конструктор: получает явное ожидание и драйвер браузера для работы со страницей
    public ProductsPage(WebDriverWait wait, WebDriver driver) {
        super(wait, driver);
    }

    // Получение заголовка страницы
    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE)).getText();
    }

    // Открывает страницу каталога по прямому URL
    public void open() {
        driver.get(BASE_URL + "inventory.html");
    }

    // Проверка: список товаров отображается на странице
    public boolean isProductsListDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PRODUCT_LIST)).isDisplayed();
    }

    // Получение количества товаров в каталоге
    public int getProductsListSize() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_LIST)).size();
    }

    // Получение количества товаров в корзине (счётчик на иконке корзины)
    public int getCartItemCount() {
        List<WebElement> badges = driver.findElements(CART_BADGE);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(wait.until(ExpectedConditions.visibilityOfElementLocated(CART_BADGE)).getText());
    }

    // Сортировка товаров по имени A → Z
    public void sortProductsByNameAZ() {
        Select sortSelect = new Select(wait.until(ExpectedConditions.elementToBeClickable(SORT_DROPDOWN)));
        sortSelect.selectByValue("az");
    }

    // Сортировка товаров по имени Z → A
    public void sortProductsByNameZA() {
        Select sortSelect = new Select(wait.until(ExpectedConditions.elementToBeClickable(SORT_DROPDOWN)));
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
        wait.until(ExpectedConditions.elementToBeClickable(SHOPPING_CART_LINK)).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }

    // Получение названия товара по индексу в списке карточек
    public String getProductName(int index) {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(PRODUCT_LIST, index));
        WebElement item = wait.until(ExpectedConditions.visibilityOf(driver.findElements(PRODUCT_LIST).get(index)));
        return item.findElement(PRODUCT_ITEM_NAME).getText();
    }

    // Получение цены товара по индексу в списке карточек
    public String getProductPrice(int index) {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(PRODUCT_LIST, index));
        WebElement item = wait.until(ExpectedConditions.visibilityOf(driver.findElements(PRODUCT_LIST).get(index)));
        return item.findElement(PRODUCT_ITEM_PRICE).getText();
    }

    // Добавление товара в корзину по индексу в списке карточек
    public void addProductToCartByIndex(int index) {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(PRODUCT_LIST, index));
        WebElement item = wait.until(ExpectedConditions.visibilityOf(driver.findElements(PRODUCT_LIST).get(index)));
        wait.until(ExpectedConditions.elementToBeClickable(item.findElement(ADD_TO_CART_ITEM_BUTTON))).click();
        // после добавления на иконке корзины появляется счётчик
        wait.until(ExpectedConditions.visibilityOfElementLocated(CART_BADGE));
    }

    // Получение коллекции названий всех товаров (для проверок и вывода)
    public List<WebElement> getProductNames() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_ITEM_NAMES));
    }

    // Клик по карточке товара, название которого содержит text
    public void clickProductByName(String text) {
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_ITEM_NAMES));
        for (WebElement product : products) {
            if (product.getText().contains(text)) {
                wait.until(ExpectedConditions.elementToBeClickable(product)).click();
                wait.until(ExpectedConditions.urlContains("inventory-item.html"));
                return;
            }
        }
        throw new RuntimeException("Товар с текстом '" + text + "' не найден");
    }

    // Добавление в корзину товара, название которого содержит text (если нужно именно в корзину)
    public void addProductToCartByName(String text) {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_LIST));
        for (WebElement item : items) {
            String name = item.findElement(PRODUCT_ITEM_NAME).getText();
            if (name.contains(text)) {
                wait.until(ExpectedConditions.elementToBeClickable(item.findElement(ADD_TO_CART_ITEM_BUTTON))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(CART_BADGE));
                return;
            }
        }
        throw new RuntimeException("Товар с текстом '" + text + "' не найден");
    }
}
