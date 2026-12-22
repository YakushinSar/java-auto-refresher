package homework12.hw12_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;

public class LocatorTest {

    /*
    3. Создать новый Java-класс, в нем для ресурса
https://www.saucedemo.com/ составить список локаторов, можно искать на ВСЕХ страницах приложения (driver.fi ndElement(<локатор>))
 для КАЖДОГО из примеров локаторов ниже:

• id
• name
• classname
• tagname
• linktext
• partiallinktext
• xpath:
- поиск по атрибуту, например By.xpath("//tag[@attribute='value']");
- поиск по тексту, например By.xpath("//tag[text()='text']");
- поиск по частичному совпадению атрибута, например By.xpath("//tag[contains(@attribute,'text')]");
- поиск по частичному совпадению текста, например By.xpath("//tag[contains(text(),'text')]");
- ancestor, например //*[text()='Enterprise Testing']//ancestor::div
- descendant
- following
- parent
- preceding
- *поиск элемента с условием AND, например //input[@class='_2zrpKA_1dBPDZ' and @type='text']
• css:
- .class
- .class1.class2
- .class1 .class2
- #id
- tagname
- tagname.class
- [attribute=value]
- [attribute~=value]
- [attribute|=value]
- [attribute^=value]
- [attribute$=value]
- [attribute*=value]
     */
    @Test
    public void checkLocators() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.saucedemo.com/");

        // id, name, classname, tagname
        driver.findElement(By.id("user-name"));
        driver.findElement(By.name("user-name"));
        driver.findElement(By.className("login_logo"));
        driver.findElement(By.tagName("input"));

        // xpath с условием AND
        driver.findElement(By.xpath("//input[@id='user-name' and @name='user-name']"));

        // css: .class1 .class2, #id, [attribute=value], [attribute~=value], [attribute|=value], [attribute$=value]
        driver.findElement(By.cssSelector(".login_container .login_logo"));
        driver.findElement(By.cssSelector("#user-name"));
        driver.findElement(By.cssSelector("input[name='user-name']"));
        driver.findElement(By.cssSelector("[class~='btn_action']"));
        driver.findElement(By.cssSelector("html[lang|='en']"));
        driver.findElement(By.cssSelector("input[id$='user-name']"));

        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@id='login-button']")).click();

        driver.findElement(By.linkText("LinkedIn"));
        driver.findElement(By.partialLinkText("Linked"));
        driver.findElement(By.xpath("//div[text()='Swag Labs']"));
        driver.findElement(By.xpath("//button[contains(@id, 'add-to-cart')]"));
        driver.findElement(By.xpath("//*[contains(text(), 'cart')]"));
        driver.findElement(By.xpath("//button[text()='Add to cart']//ancestor::div[@class='inventory_item']"));
        driver.findElement(By.xpath("//div[@class='inventory_item']//descendant::button"));
        driver.findElement(By.xpath("//div[@class='app_logo']/following::button"));
        driver.findElement(By.xpath("//button[text()='Add to cart']/parent::div"));
        driver.findElement(By.xpath("//div[@id='shopping_cart_container']/preceding::div"));

        driver.findElement(By.cssSelector(".app_logo"));
        driver.findElement(By.cssSelector(".btn.btn_primary"));
        driver.findElement(By.cssSelector("button"));
        driver.findElement(By.cssSelector("button.btn_inventory"));
        driver.findElement(By.cssSelector("[id^='add-to-cart']"));
        driver.findElement(By.cssSelector("[class*='inventory']"));

        driver.quit();
    }
}
