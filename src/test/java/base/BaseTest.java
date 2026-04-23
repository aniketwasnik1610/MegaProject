package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.time.Duration;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initializeDriver(String browser, String gridUrl) throws Exception {

        WebDriver webDriver;

        if (gridUrl != null && !gridUrl.isEmpty()) {
            // GRID
            ChromeOptions options = new ChromeOptions();
            options.setBrowserVersion("latest");
            webDriver = new RemoteWebDriver(new URL(gridUrl), options);
        } else {
            // LOCAL (recommended)
            ChromeOptions options = new ChromeOptions();
            webDriver = new ChromeDriver(options);
        }

        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}