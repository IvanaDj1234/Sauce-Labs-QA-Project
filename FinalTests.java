package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;

public class FinalTests {

    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void logoutTest() {
        productsPage.openMenu();
        productsPage.logout();

        Assert.assertTrue(loginPage.isLoginButtonDisplayed());

        System.out.println("Logout test passed!");
    }

    @Test
    public void continueShoppingTest() {
        productsPage.openCart();
        cartPage.continueShopping();

        Assert.assertEquals(productsPage.getPageTitle(), "Products");

        System.out.println("Continue shopping test passed!");
    }

    @Test
    public void checkoutWithEmptyFieldsTest() {
        productsPage.addBackpackToCart();
        productsPage.openCart();
        cartPage.clickCheckout();

        checkoutPage.clickContinue();

        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains("First Name is required")
        );

        System.out.println("Checkout validation test passed!");
    }

    @Test
    public void completePurchaseTest() {
        productsPage.addBackpackToCart();
        productsPage.openCart();
        cartPage.clickCheckout();

        checkoutPage.enterFirstName("Test");
        checkoutPage.enterLastName("User");
        checkoutPage.enterPostalCode("11000");

        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getCompleteMessage(),
                "Thank you for your order!"
        );

        System.out.println("Complete purchase test passed!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
