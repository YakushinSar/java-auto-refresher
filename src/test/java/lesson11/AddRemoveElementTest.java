package lesson11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

//В названии класса в начале или конце должно присутствовать слово Test
public class AddRemoveElementTest {

    @Test
/*
Слово test в названии метода необязательно писать(В JUnit 3 нужно было, чтобы метод начинался с test (т.к. аннотаций
ещё не было), В JUnit 4 и 5 — достаточно аннотации @Test, название может быть любым), а аннотация @Test обязательна
*/
    public void checkAddRemoveElement() {
        //в options задаются опции, настройки для нашего драйвера. Опции объявляются ДО объявления драйвера и потом передаются в драйвер
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notfications");
        //options.addArguments("--headless");

        //определяем драйвер и браузер с которым хотим работать и в него передаем опции
        WebDriver driver = new ChromeDriver(options);
        //объявляем softAssert для проверок, чтобы проверки не падали на первой и программа не прекращала работу
        SoftAssert softAssert = new SoftAssert();

        //настройка драйвера с помощью .manage
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //открывает страницу по указанному url
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        int sizeElements = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        softAssert.assertEquals(sizeElements, 2);

        driver.findElement(By.xpath("//button[text()='Delete']")).click();
        int sizeElements1 = driver.findElements(By.xpath("//button[text()='Delete']")).size();
        softAssert.assertEquals(sizeElements1, 1);

        //проверки не падают сразу, копятся в объекте и  assertAll() в конце отдаёт все ошибки разом и прерывает тест
        softAssert.assertAll();

        //закрывает браузер
        driver.quit();
    }
}
