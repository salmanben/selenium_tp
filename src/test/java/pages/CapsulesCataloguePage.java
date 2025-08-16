package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CapsulesCataloguePage extends BasePage {

    public CapsulesCataloguePage(WebDriver driver) {
        super(driver);
    }

    public void clickAddToBasket(String capsuleName, int quantity) {
        By plusBtnSelector = By.cssSelector("button.AddToBagButton[data-qa='" + capsuleName + "']");
        WebElement plusButton = wait.until(ExpectedConditions.elementToBeClickable(plusBtnSelector));
        plusButton.click();

        WebElement quantityField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("ta-quantity-selector__custom-field")
        ));
        quantityField.clear();
        quantityField.sendKeys(String.valueOf(quantity));

        WebElement addToBasketBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("ta-quantity-selector__custom-ok")
        ));
        addToBasketBtn.click();
    }
}
