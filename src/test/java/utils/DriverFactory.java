package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            try {
                if ("true".equalsIgnoreCase(System.getenv("CI"))) {
                    String remoteUrl = System.getenv().getOrDefault("CHROME_URL", "http://chrome:4444/wd/hub");
                    ChromeOptions options = buildRemoteChromeOptions();
                    driver = new RemoteWebDriver(new URL(remoteUrl), options);
                } else {
                    ChromeOptions options = buildLocalChromeOptions();
                    driver = new ChromeDriver(options);
                }
            } catch (Exception e) {
                throw new RuntimeException("Impossible d'initialiser le WebDriver", e);
            }
        }
        return driver;
    }

    private static ChromeOptions buildLocalChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        return options;
    }

    private static ChromeOptions buildRemoteChromeOptions() {
        ChromeOptions options = buildLocalChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        return options;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
