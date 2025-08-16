package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CookiesPage extends BasePage{

    private static final Logger logger = LoggerFactory.getLogger(CookiesPage.class);

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptCookiesBtn;

    public CookiesPage(WebDriver driver) {
        super(driver);
    }

    public void handleCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesBtn));
            acceptCookiesBtn.click();
        } catch (TimeoutException exception) {
            logger.warn("Cookies banner not displayed or already accepted.");
        }
    }
}
