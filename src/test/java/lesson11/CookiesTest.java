package lesson11;


import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class CookiesTest {

    @Test
    public void checkAddRemoveElement() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.onliner.by/");
// получаем все куки
        Set<Cookie> cookies = driver.manage().getCookies();
        System.out.println("Наши куки:");
        for (Cookie cookie : cookies) {
            System.out.println(cookie.getName() + ":" + cookie.getValue());
        }
// добавляем куки
        Cookie perfLab = new Cookie("perf_lab", "QA");
        driver.manage().addCookie(perfLab);
// получение куки по имени
        Cookie perfLab1 = driver.manage().getCookieNamed("perf_lab");

        driver.quit();
    }
}

