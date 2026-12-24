package homework14.hw14_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class FramesTest extends BaseTest {

    /*
    d. Frames, только iFrame, а Nested Frames не нужно
    - Открыть iFrame
    - Проверить, что текст внутри параграфа равен “Your content goes here.”
     */
    @Test
    public void checkFrames() {
        driver.get("https://the-internet.herokuapp.com/frames");
        driver.findElement(By.xpath("//a[text()='iFrame']")).click();
        // дождаться iFrame редактора TinyMCE и переключиться внутрь него
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));
        // найти параграф внутри iFrame и проверить, что его текст равен “Your content goes here.”
        WebElement content = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("p")));
        softAssert.assertEquals(content.getText(), "Your content goes here.");
        // вернуться в основной документ страницы
        driver.switchTo().defaultContent();
    }
}
