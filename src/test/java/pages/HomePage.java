package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage{

    @FindBy(css = "[data-qa='menu_coffee']")
    private WebElement coffeeMenuLink;
    @FindBy(css = "[data-qa='submenu_original_coffees']")
    private WebElement originalCoffeeMenuLink;
    @FindBy(css = "[data-qa='submenu_vertuo_coffees']")
    private WebElement vertuoCoffeeMenuLink;
    @FindBy(id = "ta-mini-basket__open")
    private WebElement miniBasketOpenBtn;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public CapsulesCataloguePage clickOriginalCoffeeMenuLink() {
        hoverOnCoffeeMenuLink();
        wait.until(ExpectedConditions.elementToBeClickable(originalCoffeeMenuLink));
        originalCoffeeMenuLink.click();
        return new CapsulesCataloguePage(driver);
    }

    public CapsulesCataloguePage clickVertuoCoffeeMenuLink() {
        hoverOnCoffeeMenuLink();
        wait.until(ExpectedConditions.elementToBeClickable(vertuoCoffeeMenuLink));
        vertuoCoffeeMenuLink.click();
        return new CapsulesCataloguePage(driver);
    }

    private void hoverOnCoffeeMenuLink() {
        wait.until(ExpectedConditions.visibilityOf(coffeeMenuLink));
        actions.moveToElement(coffeeMenuLink).perform();
    }

    public BasketPage clickMiniBasketOpenBtn() {
        wait.until(ExpectedConditions.attributeContains(miniBasketOpenBtn, "class", "MiniBasketButton--not-empty"));
        wait.until(ExpectedConditions.elementToBeClickable(miniBasketOpenBtn));
        miniBasketOpenBtn.click();
        return new BasketPage(driver);
    }
}
