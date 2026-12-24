package lesson14;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Js {

    WebDriver driver;

    //    клик по элементу с помощью js
    public void jsClick(By locator) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(locator);
//  .executeScript означает выполнить скрипт указанный в кавычках
        js.executeScript("arguments[0].click();", element);
    }
}
