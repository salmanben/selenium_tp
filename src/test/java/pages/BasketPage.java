package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class BasketPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(BasketPage.class);

    @FindBy(id = "ta-mini-basket__checkout")
    private WebElement checkoutBtn;

    public BasketPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage clickCheckoutBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
        checkoutBtn.click();
        wait.until(d -> d.getTitle().toLowerCase().contains("login"));
        return new LoginPage(driver);
    }

    public boolean isProductWithQuantityInBasket(String productName, int quantity) {
        try {
            String capsuleXpath = "//div[contains(@class, 'MiniBasketItem__title')]/child::span[contains(text(), '" + productName + "')]" +
                    "/ancestor::div[contains(@class, 'MiniBasketItem')]";
            WebElement capsule = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath(capsuleXpath)
            ));

            By quantityLocator = By.cssSelector("div.AddToBagButtonSmall__quantity");
            wait.until(ExpectedConditions.visibilityOfNestedElementsLocatedBy(capsule, quantityLocator));
            WebElement quantityElement = capsule.findElement(quantityLocator);

            String quantityText = quantityElement.getText().trim();
            return Integer.parseInt(quantityText) == quantity;
        } catch (Exception e) {
            logger.error("Invalid product in basket", e);
            return false;
        }
    }

    public void removeProductFromBasket(String productName) {
        String productInfoXpath = "//div[contains(@class, 'MiniBasketItem__title')]/span[contains(text(), '" + productName + "')]/parent::div";
        WebElement productInfoSection = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(productInfoXpath))
        );

        By removeBtnLocator = By.cssSelector("button.minicart-remove-btn");
        wait.until(ExpectedConditions.visibilityOfNestedElementsLocatedBy(productInfoSection, removeBtnLocator));
        WebElement removeButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        productInfoSection.findElement(removeBtnLocator)
                )
        );

        removeButton.click();
    }

    public boolean isBasketEmpty() {
        try {
            shortWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".MiniBasketDropdown__content-empty")
            ));
            return true;
        }catch (Exception e) {
            return false;
        }
    }

}
