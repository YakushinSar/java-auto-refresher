package homework14.hw14_2.tests;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.*;

/**
 * Тесты страницы каталога товаров (ProductsPage): отображение списка и его размер,
 * добавление товара в корзину и переключение сортировки.
 * Перед каждым тестом выполняется предусловие transitionToProductPage().
 */
public class ProductsTest extends BaseTest {

    // Предусловие: открытие страницы входа и авторизация под standard_user
    private void transitionToProductPage() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    // Проверка: на странице каталога отображается список товаров
    @Test
    public void productsListDisplayed() {
        transitionToProductPage();

        assertTrue(productsPage.isProductsListDisplayed());
    }

    // Проверка: в каталоге отображаются 6 товаров
    @Test
    public void productsListDisplayedSize() {
        transitionToProductPage();

        assertEquals(productsPage.getProductsListSize(), 6);
    }

    // Проверка: после нажатия Add to cart счётчик корзины увеличивается до 1
    @Test
    public void addToCartButtonAddsProduct() {
        transitionToProductPage();
        productsPage.addProductToCartByIndex(0);
        int cartCount = productsPage.getCartItemCount();

        assertEquals(cartCount, 1);
    }

    // Проверка: переключение сортировки A → Z на Z → A меняет первый товар в списке
    @Test
    public void productSortingWorks() {
        transitionToProductPage();
        productsPage.sortProductsByNameAZ();
        String firstNameAZ = productsPage.getFirstProductName();
        productsPage.sortProductsByNameZA();
        String firstNameZA = productsPage.getFirstProductName();

        assertNotEquals(firstNameAZ, firstNameZA);
    }

    // Проверка: коллекция названий товаров содержит 6 элементов и ожидаемое имя
    @Test
    public void productsCollectionNotEmptyAndContainsExpectedNames() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        List<WebElement> products = productsPage.getProductNames();
        assertEquals(products.size(), 6, "В каталоге должно быть 6 товаров");
        // проверка, что среди названий есть ожидаемые
        List<String> names = products.stream().map(WebElement::getText).toList();
        assertTrue(names.contains("Sauce Labs Backpack"));
    }

    // Проверка: клик по товару по частичному имени открывает карточку товара
    @Test
    public void clickProductByNameOpensProductDetails() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        productsPage.clickProductByName("Backpack"); // содержит "Sauce Labs Backpack"
        assertTrue(driver.getCurrentUrl().contains("inventory-item.html"), "Не открылась карточка товара");
    }

    // Проверка: обращение к первому товару по индексу 0 возвращает ожидаемое название
    @Test
    public void firstProductByIndexIsCorrect() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        String firstName = productsPage.getProductName(0);
        assertEquals(firstName, "Sauce Labs Backpack");
    }

    // Проверка: корзина пуста до добавления товаров
    @Test
    public void cartIsEmptyBeforeAddingProducts() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.clickCartBadge();

        assertEquals(cartPage.getCartItemsCount(), 0, "Корзина должна быть пуста изначально");
    }
}
