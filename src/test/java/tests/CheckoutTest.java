package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                configReader.getProperty("username"),
                configReader.getProperty("password")
        );

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.clickCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.completeCheckoutInfo(
                configReader.getProperty("firstName"),
                configReader.getProperty("lastName"),
                configReader.getProperty("postalCode")
        );
        checkoutPage.clickFinish();

        Assert.assertEquals(checkoutPage.getCompleteMessage(), "Thank you for your order!");
    }
}
