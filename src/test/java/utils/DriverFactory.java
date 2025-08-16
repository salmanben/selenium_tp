package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        ChromeOptions options = new ChromeOptions();
        if(driver == null) {
            try {
                if("true".equalsIgnoreCase(System.getenv("CI"))) {
                    String remoteUrl = System.getenv().getOrDefault("CHROME_URL", "http://chrome:4444/wd/hub");
                    driver = new RemoteWebDriver(new URL(remoteUrl), options);
                }else {
                    driver = new ChromeDriver(options);
                }
            }catch (Exception e) {
                throw new RuntimeException("Failed to initialize driver", e);
            }
        }

        return driver;
    }

    public static void quitDriver() {
        if(driver != null) {
           driver.quit();
           driver = null;
        }
    }
}
