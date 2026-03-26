package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test
    public void addProductToCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                configReader.getProperty("username"),
                configReader.getProperty("password")
        );

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.getInventoryTitle(), "Products");

        productsPage.addBackpackToCart();
        productsPage.clickCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getCartItemName(), "Sauce Labs Backpack");
    }

    @Test
    public void removeProductFromCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                configReader.getProperty("username"),
                configReader.getProperty("password")
        );

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.clickCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getCartItemName(), "Sauce Labs Backpack");
        cartPage.clickRemove();
    }
}
