package homework14.hw14_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class DynamicControlsTest extends BaseTest {

    /*
    b. Dynamic Controls
    - нажать на кнопку Remove около чекбокса
    - дождаться надписи “It’s gone”
    - проверить, что чекбокса нет
    - найти инпут
    - проверить, что он disabled
    - нажать на кнопку
    - дождаться надписи “It's enabled!”
    - проверить, что инпут enabled
     */
    @Test
    public void dynamicControlsTest() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        // нажать на кнопку Remove около чекбокса
        driver.findElement(By.xpath("//*[text() = 'Remove']")).click();
        // дождаться надписи “It's gone!” и проверить её текст
        String removeMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message"))).getText();
        softAssert.assertEquals(removeMessage, "It's gone!");
        // дождаться исчезновения чекбокса и проверить, что его нет на странице
        boolean checkbox = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("checkbox")));
        softAssert.assertTrue(checkbox);
        // найти текстовый инпут
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type=\"text\"]")));
        // проверить, что инпут disabled
        softAssert.assertFalse(input.isEnabled());
        // нажать на кнопку Enable
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Enable']"))).click();
        // дождаться надписи “It's enabled!” в форме input-example и проверить её текст
        String enabledMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@id='input-example']//p[@id='message']"))).getText();
        softAssert.assertEquals(enabledMessage, "It's enabled!");
        // проверить, что инпут enabled
        softAssert.assertTrue(input.isEnabled());
    }
}
