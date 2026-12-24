package homework14.hw14_2.tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Тесты страницы ввода данных покупателя (CheckoutInfoPage): открытие формы,
 * отображение полей, ошибка при пустых полях и успешный переход далее.
 */
public class CheckoutInfoTest extends BaseTest {

    // Предусловие: авторизация, добавление товаров в корзину и переход на страницу CheckoutInfoPage
    private void addCartToCheckoutInfo() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCartByIndex(0);
        productsPage.addProductToCartByIndex(1);
        productsPage.clickCartBadge();
        cartPage.clickCheckoutButton();
    }

    // Проверка: форма оформления заказа открывается
    @Test
    public void checkoutFormOpens() {
        addCartToCheckoutInfo();

        assertEquals(checkoutInfoPage.getTitle(), "Checkout: Your Information");
    }

    // Проверка: поля First Name, Last Name и Zip/Postal Code отображаются
    @Test
    public void checkoutFormFieldsDisplayed() {
        addCartToCheckoutInfo();

        assertTrue(checkoutInfoPage.areAllFieldsDisplayed(), "Не все поля формы отображаются");
    }

    // Проверка: отображается ошибка, если обязательные поля не заполнены
    @Test
    public void checkoutWithEmptyFieldsShowsError() {
        addCartToCheckoutInfo();
        checkoutInfoPage.addData("", "", "");
        checkoutInfoPage.clickContinueButton();

        assertEquals(checkoutInfoPage.getErrorMessage(), "Error: First Name is required");
    }

    // Проверка: успешный переход на следующий шаг после заполнения формы
    @Test
    public void successfulContinueAfterFillingForm() {
        addCartToCheckoutInfo();
        checkoutInfoPage.addData("Ivanov", "Ivan", "12345");
        checkoutInfoPage.clickContinueButton();

        assertEquals(checkoutOverviewPage.getTitle(), "Checkout: Overview");
    }
}
