package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseDriver {

    public static WebDriver driver;

    public static void startBrowser() {

        // ✅ Auto download & setup chromedriver
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    public static void closeBrowser() {
        driver.quit();
    }
}

