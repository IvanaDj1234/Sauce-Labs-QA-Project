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

public class LoginTest {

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

    @DataProvider (name="users")
    public Object[]users() {
        return new Object[][]{
                {"locked_out_user", "secret_sauce", false},
                {"problem_user", "secret_sauce", true},
                {"performance_glitch_user", "secret_sauce", true},
                {"error_user", "secret_sauce", true},
                {"visual_user", "secret_sauce", true}
        };
    }
    // Test 1 - Successful login
    @Test
    public void successfulLogin() {

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );

        System.out.println("Successful login test passed!");
    }

    // Test 2 - Unsuccessful login
    @Test
    public void unsuccessfulLogin() {

        loginPage.login("wrong_user", "wrong_password");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Username and password do not match"
                )
        );

        System.out.println("Unsuccessful login test passed!");
    }

    @Test(dataProvider = "users")
public void testLogWithDifferentUsers(String username, String password, boolean expectedSuccess){
        loginPage.login(username,password);
        if(expectedSuccess){
            Assert.assertEquals(productsPage.getPageTitle(),"Products");
        } else {
            Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
        }
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
