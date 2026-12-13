
package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;

import java.util.ArrayList;
import java.util.Collections;

public class ProductsTest {

    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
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
    public void verifyProductsPageForAllUsers(String username, String password) {
        loginPage.login(username, password);

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );

        System.out.println(username + " - Products page test passed!");
    }

    @Test(dataProvider = "users")
    public void verifyProductsCountForAllUsers(String username, String password) {
        loginPage.login(username, password);

        Assert.assertEquals(
                productsPage.getProductsCount(),
                6
        );

        System.out.println(username + " - Products count test passed!");
    }

    @Test
    public void sortProductsAtoZ() {
        loginPage.login("standard_user", "secret_sauce");

        productsPage.sortProducts("az");

        ArrayList<String> actualNames = productsPage.getProductNames();
        ArrayList<String> expectedNames = new ArrayList<>(actualNames);

        Collections.sort(expectedNames);

        Assert.assertEquals(actualNames, expectedNames);

        System.out.println("Sort A to Z test passed!");
    }

    @Test
    public void sortProductsZtoA() {
        loginPage.login("standard_user", "secret_sauce");

        productsPage.sortProducts("za");

        ArrayList<String> actualNames = productsPage.getProductNames();
        ArrayList<String> expectedNames = new ArrayList<>(actualNames);

        Collections.sort(expectedNames, Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedNames);

        System.out.println("Sort Z to A test passed!");
    }

    @Test
    public void sortPricesLowToHigh() {
        loginPage.login("standard_user", "secret_sauce");

        productsPage.sortProducts("lohi");

        ArrayList<Double> actualPrices = productsPage.getProductPrices();
        ArrayList<Double> expectedPrices = new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices);

        System.out.println("Sort prices low to high test passed!");
    }

    @Test
    public void sortPricesHighToLow() {
        loginPage.login("standard_user", "secret_sauce");

        productsPage.sortProducts("hilo");

        ArrayList<Double> actualPrices = productsPage.getProductPrices();
        ArrayList<Double> expectedPrices = new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices, Collections.reverseOrder());

        Assert.assertEquals(actualPrices, expectedPrices);

        System.out.println("Sort prices high to low test passed!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}



