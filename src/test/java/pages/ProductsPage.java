package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    By inventoryTitle = By.className("title");
    By addBackpackToCart = By.id("add-to-cart-sauce-labs-backpack");
    By cartIcon = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getInventoryTitle() {
        return driver.findElement(inventoryTitle).getText();
    }

    public void addBackpackToCart() {
        driver.findElement(addBackpackToCart).click();
    }

    public void clickCart() {
        driver.findElement(cartIcon).click();
    }
}