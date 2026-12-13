package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;

public class CartTest {

    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
    }

    @DataProvider(name = "users")
    public Object[][] users() {
        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"problem_user", "secret_sauce"},
                {"performance_glitch_user", "secret_sauce"},
                {"error_user", "secret_sauce"},
                {"visual_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "users")
    public void addProductToCartForAllUsers(String username, String password) {
        loginPage.login(username, password);

        productsPage.addBackpackToCart();
        System.out.println("Cart badge after adding: " + driver.findElements(By.className("shopping_cart_badge")).size());
        productsPage.openCart();
        System.out.println("Current URL" + driver.getCurrentUrl());
        System.out.println("Cart items found: " + cartPage.getCartItemsCount());
        Assert.assertEquals(cartPage.getCartItemsCount(),1);
        //productsPage.openCart();
        //
        //        Assert.assertEquals(cartPage.getCartItemsCount(), 1);
        //
        //        System.out.println(username + " - Add product to cart test passed!");
    }

    @Test(dataProvider = "users")
    public void verifyProductInCartForAllUsers(String username, String password) {
        loginPage.login(username, password);

        productsPage.addBackpackToCart();
        System.out.println("Button after click: " + productsPage.getBackpackButtonText());
        System.out.println("Cart badge: " + driver.findElements(By.className("shopping_cart_badge")).size());
        productsPage.openCart();

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack"
        );

        System.out.println(username + " - Verify product in cart test passed!");
    }

    @Test
    public void removeProductFromCart() {
        loginPage.login("standard_user", "secret_sauce");

        productsPage.addBackpackToCart();
        productsPage.openCart();

        cartPage.removeProduct();

        Assert.assertTrue(cartPage.isCartEmpty());

        System.out.println("Remove product from cart test passed!");
    }

    @Test
    public void verifyCartPageTitle() {
        loginPage.login("standard_user", "secret_sauce");

        productsPage.openCart();

        Assert.assertEquals(
                cartPage.getCartTitle(),
                "Your Cart"
        );

        System.out.println("Cart page title test passed!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
