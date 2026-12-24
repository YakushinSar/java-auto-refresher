package lesson14.tests;

import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class LoginTest extends BaseTest {

    @Test
    public void checkLoginWithPositiveCred() {
        loginPage.open();
//        проверяем что страница загрузилась
        loginPage.isPageOpened();
        loginPage.login("standard_user", "secret_sauce");

        assertEquals(productsPage.getTitle(), "Products");
    }

    @Test
    public void checkLoginWithEmptyPassword() {
        loginPage.open();
        loginPage.isPageOpened();
        loginPage.login("standard_user", "");

        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
    }

    @Test
    public void checkLoginWithEmptyUser() {
        loginPage.open();
        loginPage.isPageOpened();
        loginPage.login("", "secret_sauce");

        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
    }

    @Test
    public void checkLoginWithNegativeCred() {
        loginPage.open();
        loginPage.isPageOpened();
        loginPage.login("lesson9/test", "lesson9/test");

        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in" +
                " this service");
    }
}
