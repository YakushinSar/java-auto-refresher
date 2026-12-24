package homework14.hw14_2.tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

/**
 * Тесты страницы авторизации (LoginPage): позитивный вход и негативные сценарии
 * с пустым логином, пустым паролем и неверными учётными данными.
 */
public class LoginTest extends BaseTest {

    // Проверка: вход с валидными данными открывает каталог (заголовок "Products")
    @Test
    public void checkLoginWithPositiveCred() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertEquals(productsPage.getTitle(), "Products");
    }

    // Проверка: пустой пароль — отображается ошибка "Password is required"
    @Test
    public void checkLoginWithEmptyPassword() {
        loginPage.open();
        loginPage.login("standard_user", "");

        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
    }

    // Проверка: пустой логин — отображается ошибка "Username is required"
    @Test
    public void checkLoginWithEmptyUser() {
        loginPage.open();
        loginPage.login("", "secret_sauce");

        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
    }

    // Проверка: неверные логин и пароль — отображается ошибка несовпадения данных
    @Test
    public void checkLoginWithNegativeCred() {
        loginPage.open();
        loginPage.login("test", "test");

        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
    }
}
