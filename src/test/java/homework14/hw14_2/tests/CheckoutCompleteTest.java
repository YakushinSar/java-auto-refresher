package homework14.hw14_2.tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Тесты страницы завершения заказа (CheckoutCompletePage): сообщение об успешном заказе
 * и возврат в каталог по кнопке Back Home.
 */
public class CheckoutCompleteTest extends BaseTest {

    // Предусловие: авторизация, добавление товаров, оформление заказа до страницы CheckoutCompletePage
    private void addCheckoutOverviewToCheckoutComplete() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCartByIndex(0);
        productsPage.addProductToCartByIndex(1);
        productsPage.clickCartBadge();
        cartPage.clickCheckoutButton();
        checkoutInfoPage.addData("Ivanov", "Ivan", "12345");
        checkoutInfoPage.clickContinueButton();
        checkoutOverviewPage.clickFinishButton();
    }

    // Проверка: после завершения заказа отображается сообщение об успешном заказе
    @Test
    public void successMessageDisplayed() {
        addCheckoutOverviewToCheckoutComplete();
        String actualMessage = checkoutCompletePage.getSuccessMessage();

        assertEquals(actualMessage, "Thank you for your order!");
    }

    // Проверка: кнопка Back Home возвращает на страницу каталога
    @Test
    public void backHomeButtonReturnsToCatalog() {
        addCheckoutOverviewToCheckoutComplete();
        checkoutCompletePage.clickBackHomeButton();

        assertTrue(productsPage.isProductsListDisplayed());
    }
}
