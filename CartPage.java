package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By cartTitle = By.className("title");
    By cartItems = By.className("cart_item");
    By productName = By.className("inventory_item_name");
    By removeButton = By.id("remove-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By continueShoppingButton = By.id("continue-shopping");
    By checkoutButton = By.id("checkout");


    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public String getCartTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartTitle)
        ).getText();
    }


    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }


    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }


    public void removeProduct() {
        driver.findElement(removeButton).click();
    }


    public String getCartBadge() {
        return driver.findElement(cartBadge).getText();
    }

    public boolean isCartEmpty() {
        return driver.findElements(cartItems).isEmpty();
    }

    public void continueShopping() {
        driver.findElement(continueShoppingButton).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

}


