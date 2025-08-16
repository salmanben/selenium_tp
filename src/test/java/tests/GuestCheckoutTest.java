package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverFactory;
import com.aventstack.extentreports.ExtentTest;
import utils.ExtentTestListener;

@ExtendWith(ExtentTestListener.class)
public class GuestCheckoutTest {

    private static final String HOME_PAGE_URL = "https://www.nespresso.com/fr/en";
    private static final String ORIGINAL_COFFEE_CAPSULE_NAME = "Coconut Vanilla Flavour Over Ice";
    private static final String VERTUO_COFFEE_CAPSULE_NAME = "Coconut Vanilla Flavour Over Ice";
    private static final int QUANTITY = 10;

    private WebDriver driver;
    private ExtentTest test;

    @BeforeEach
    void init() {
        driver = DriverFactory.getDriver();
        test = ExtentTestListener.getTest();
    }

    @Test
    void should_redirect_guest_to_login_when_checking_out_original_coffee() {
        driver.get(HOME_PAGE_URL);
        test.info("Opened Nespresso homepagee");

//        CookiesPage cookiesPage = new CookiesPage(driver);
//        cookiesPage.handleCookies();
//        test.info("Accepted cookies");
//
//        HomePage homePage = new HomePage(driver);
//
//        CapsulesCataloguePage capsulesCataloguePage = homePage.clickOriginalCoffeeMenuLink();
//        test.info("Navigated to Original coffee catalogue");
//
//        capsulesCataloguePage.clickAddToBasket(ORIGINAL_COFFEE_CAPSULE_NAME, QUANTITY);
//        test.info("Added Original coffee capsule '" + ORIGINAL_COFFEE_CAPSULE_NAME + "' x" + QUANTITY + " to basket");
//
//        BasketPage basketPage = homePage.clickMiniBasketOpenBtn();
//        test.info("Open basket");
//        boolean isProductWithQuantityInBasket = basketPage.isProductWithQuantityInBasket(ORIGINAL_COFFEE_CAPSULE_NAME, QUANTITY);
//        Assertions.assertTrue(isProductWithQuantityInBasket);
//
//        LoginPage loginPage = basketPage.clickCheckoutBtn();
//        test.info("Clicked checkout as guest");
//
//        Assertions.assertTrue(loginPage.isUserInLoginPage());
    }
//
//    @Test
//    void should_redirect_guest_to_login_when_checking_out_vertuo_coffee() {
//        driver.get(HOME_PAGE_URL);
//        test.info("Opened Nespresso homepage");
//
//        CookiesPage cookiesPage = new CookiesPage(driver);
//        cookiesPage.handleCookies();
//        test.info("Accepted cookies");
//
//        HomePage homePage = new HomePage(driver);
//
//        CapsulesCataloguePage capsulesCataloguePage = homePage.clickVertuoCoffeeMenuLink();
//        test.info("Navigated to Vertuo coffee catalogue");
//
//        capsulesCataloguePage.clickAddToBasket(VERTUO_COFFEE_CAPSULE_NAME, QUANTITY);
//        test.info("Added Vertuo coffee capsule '" + VERTUO_COFFEE_CAPSULE_NAME + "' x" + QUANTITY + " to basket");
//
//        BasketPage basketPage = homePage.clickMiniBasketOpenBtn();
//        test.info("Open basket");
//        boolean isProductWithQuantityInBasket = basketPage.isProductWithQuantityInBasket(VERTUO_COFFEE_CAPSULE_NAME, QUANTITY);
//        Assertions.assertTrue(isProductWithQuantityInBasket);
//
//        LoginPage loginPage = basketPage.clickCheckoutBtn();
//        test.info("Clicked checkout as guest");
//
//        Assertions.assertTrue(loginPage.isUserInLoginPage());
//    }
//
//    @Test
//    void should_remove_product_from_basket() {
//        driver.get(HOME_PAGE_URL);
//        test.info("Opened Nespresso homepage");
//
//        CookiesPage cookiesPage = new CookiesPage(driver);
//        cookiesPage.handleCookies();
//        test.info("Accepted cookies");
//
//        HomePage homePage = new HomePage(driver);
//
//        CapsulesCataloguePage capsulesCataloguePage = homePage.clickOriginalCoffeeMenuLink();
//        test.info("Navigated to Original coffee catalogue");
//
//        capsulesCataloguePage.clickAddToBasket(ORIGINAL_COFFEE_CAPSULE_NAME, QUANTITY);
//        test.info("Added Original coffee capsule '" + ORIGINAL_COFFEE_CAPSULE_NAME + "' x" + QUANTITY + " to basket");
//
//        BasketPage basketPage = homePage.clickMiniBasketOpenBtn();
//        test.info("Open basket");
//        boolean isProductWithQuantityInBasket = basketPage.isProductWithQuantityInBasket(ORIGINAL_COFFEE_CAPSULE_NAME, QUANTITY);
//        Assertions.assertTrue(isProductWithQuantityInBasket);
//
//        basketPage.removeProductFromBasket(ORIGINAL_COFFEE_CAPSULE_NAME);
//        test.info("Remove product " + ORIGINAL_COFFEE_CAPSULE_NAME + " from basket");
//
//        Assertions.assertTrue(basketPage.isBasketEmpty());
//    }

    @AfterEach
    void quitDriver() {
        DriverFactory.quitDriver();
    }
}
