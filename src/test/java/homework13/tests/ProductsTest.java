package homework13.tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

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
}
