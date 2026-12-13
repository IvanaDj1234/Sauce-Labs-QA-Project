
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By pageTitle = By.className("title");
    By products = By.className("inventory_item");
    By productNames = By.className("inventory_item_name");
    By productPrices = By.className("inventory_item_price");
    By sortDropdown = By.className("product_sort_container");
    By menuButton = By.id("react-burger-menu-btn");
    By logoutButton = By.id("logout_sidebar_link");



    By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");
    By removeBackpackButton =
            By.id("remove-sauce-labs-backpack");

    By shoppingCart =
            By.className("shopping_cart_link");


    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public String getPageTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageTitle)
        ).getText();
    }

    public int getProductsCount() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(products)
        );

        return driver.findElements(products).size();
    }


    public ArrayList<String> getProductNames() {

        ArrayList<String> names = new ArrayList<>();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(productNames)
        );

        for (int i = 0; i < driver.findElements(productNames).size(); i++) {
            names.add(
                    driver.findElements(productNames).get(i).getText()
            );
        }

        return names;
    }


    public ArrayList<Double> getProductPrices() {

        ArrayList<Double> prices = new ArrayList<>();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(productPrices)
        );

        for (int i = 0; i < driver.findElements(productPrices).size(); i++) {

            String price = driver.findElements(productPrices)
                    .get(i).getText();

            prices.add(Double.parseDouble(price.replace("$", "")));
        }

        return prices;
    }


    public void sortProducts(String value) {

        Select sort = new Select(
                driver.findElement(sortDropdown)
        );

        sort.selectByValue(value);
    }


    public void addBackpackToCart() {
       wait.until(ExpectedConditions.elementToBeClickable(addBackpackButton)).click();
       wait.until(ExpectedConditions.textToBePresentInElementLocated(By.className("shopping_cart_badge"), String.valueOf(1)));
    }
   // public String getBackpackButtonText(){
     //   if (driver.findElements(removeBackpackButton).size()>0){
       //     return driver.findElements(removeBackpackButton).getLast();
      //  } return driver.findElement(addBackpackButton).getText();
   // }
   public String getBackpackButtonText() {

       if (driver.findElements(removeBackpackButton).size() > 0) {
           return driver.findElement(removeBackpackButton).getText();
       }

       return driver.findElement(addBackpackButton).getText();
   }


    public void openCart() {
        driver.findElement(shoppingCart).click();
    }

    public void openMenu() {
        driver.findElement(menuButton).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

}