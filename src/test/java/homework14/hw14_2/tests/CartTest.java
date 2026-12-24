package homework14.hw14_2.tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Тесты страницы корзины (CartPage): отображение добавленных товаров,
 * удаление товара, совпадение цены с каталогом и возврат в каталог.
 */
public class CartTest extends BaseTest {

    // Предусловие: открытие страницы входа и авторизация под standard_user
    private void transitionToProductPage() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    // Предусловие: авторизация и добавление двух товаров (первого и второго) в корзину
    private void addProductToCart() {
        transitionToProductPage();
        productsPage.addProductToCartByIndex(0);
        productsPage.addProductToCartByIndex(1);
    }

    // Проверка: после добавления товаров корзина не пуста
    @Test
    public void addedProductDisplayedInCart() {
        addProductToCart();
        productsPage.clickCartBadge();

        assertTrue(cartPage.isCartNotEmpty(), "Корзина пуста");
    }

    // Проверка: удаление первого товара уменьшает количество товаров в корзине на 1
    @Test
    public void removeFromCartWorks() {
        addProductToCart();
        productsPage.clickCartBadge();
        int beforeRemove = cartPage.getCartItemsCount();
        cartPage.removeFirstItem();
        int afterRemove = cartPage.getCartItemsCount();

        assertEquals(afterRemove, beforeRemove - 1, "Товар не удалился");
    }

    // Проверка: цена первого товара в корзине совпадает с ценой первого товара в каталоге
    @Test
    public void cartPriceMatchesCatalogPrice() {
        addProductToCart();
        String catalogPrice = productsPage.getFirstProductPrice();
        productsPage.clickCartBadge();

        assertTrue(cartPage.isPriceMatchesCatalog(catalogPrice), "Цены не совпадают");
    }

    // Проверка: кнопка Continue Shopping возвращает на страницу каталога (inventory.html)
    @Test
    public void backToCatalogWorks() {
        addProductToCart();
        productsPage.clickCartBadge();
        cartPage.backToCatalog();

        assertTrue(cartPage.isOnProductsPage(), "Не вернулись на страницу товаров");
    }

    // Проверка: товар, добавленный из списка карточек по индексу, совпадает по имени и цене в корзине
    @Test
    public void checkAddToCartInList() {
        transitionToProductPage();

        int productIndex = 3;
        String expectedName = productsPage.getProductName(productIndex);
        String expectedPrice = productsPage.getProductPrice(productIndex);
        productsPage.addProductToCartByIndex(productIndex);

        productsPage.clickCartBadge();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(cartPage.getItemName(0), expectedName, "Имя товара не совпадает");
        softAssert.assertEquals(cartPage.getItemPrice(0), expectedPrice, "Цена товара не совпадает");
        softAssert.assertAll();
    }
}
