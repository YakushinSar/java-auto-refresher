package homework14.hw14_2.tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

/**
 * Тесты страницы обзора заказа (CheckoutOverviewPage): завершение заказа по кнопке Finish.
 */
public class CheckoutOverviewTest extends BaseTest {

    // Предусловие: авторизация, добавление товаров и переход на страницу CheckoutOverviewPage
    private void addCheckoutInfoToCheckoutOverview() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCartByIndex(0);
        productsPage.addProductToCartByIndex(1);
        productsPage.clickCartBadge();
        cartPage.clickCheckoutButton();
        checkoutInfoPage.addData("Ivanov", "Ivan", "12345");
        checkoutInfoPage.clickContinueButton();
    }

    // Проверка: кнопка Finish завершает заказ и открывает страницу завершения
    @Test
    public void finishButtonCompletesOrder() {
        addCheckoutInfoToCheckoutOverview();
        checkoutOverviewPage.clickFinishButton();

        assertEquals(checkoutCompletePage.getTitle(), "Checkout: Complete!");
    }
}
