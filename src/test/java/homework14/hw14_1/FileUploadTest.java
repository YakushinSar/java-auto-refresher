package homework14.hw14_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import java.io.File;

public class FileUploadTest extends BaseTest {

    /*
    c. File Upload
    - загрузить файл
    - проверить, что имя файла на странице совпадает с именем загруженного файла
     */
    @Test
    public void checkFileUpload() {
        driver.get("https://the-internet.herokuapp.com/upload");
        // загрузить файл: передать абсолютный путь к файлу в поле выбора файла
        File file = new File("src/test/resources/My File Upload.png");
        WebElement fileInput = driver.findElement(By.xpath("//input[@id='file-upload']"));
        fileInput.sendKeys(file.getAbsolutePath());
        // нажать на кнопку Upload и дождаться результата загрузки
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='file-submit']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files")));
        // проверить, что имя файла на странице совпадает с именем загруженного файла
        String uploadedFileName = driver.findElement(By.xpath("//div[@id='uploaded-files']")).getText();
        softAssert.assertEquals(uploadedFileName, file.getName());
    }
}
