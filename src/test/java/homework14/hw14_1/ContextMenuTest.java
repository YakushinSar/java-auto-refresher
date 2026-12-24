package homework14.hw14_1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class ContextMenuTest extends BaseTest {

    /*
    a. Context Menu
    - правый клик по элементу
    - валидация текста на алерте
    - закрытие алерта
     */
    @Test
    public void checkContextMenu() {
        driver.get("https://the-internet.herokuapp.com/context_menu");
        // найти элемент, по которому нужно сделать правый клик (область #hot-spot)
        WebElement contextMenu = driver.findElement(By.xpath("//div[@id='hot-spot']"));
        // навести курсор и выполнить правый клик по элементу
        Actions actions = new Actions(driver);
        actions
                .contextClick(contextMenu)
                .perform();
        // дождаться появления JS-алерта
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        // валидация текста на алерте
        String alertText = alert.getText();
        softAssert.assertEquals(alertText, "You selected a context menu");
        // закрыть алерт (нажать OK) и проверить, что он больше не отображается
        alert.accept();
        boolean alertIsClosed = wait.until(ExpectedConditions.not(ExpectedConditions.alertIsPresent()));
        softAssert.assertEquals(alertIsClosed, true);
    }
}
