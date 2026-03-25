package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AddCartPage;
import pages.HomePage;
import pages.LoginPage;
import utils.Screenshot;

import static utils.BaseTest.driver;

public class Test06_PurchaseSteps {
    HomePage home;
    AddCartPage c;
    LoginPage loginPage;

    @Then("user lists all products")
    public void user_lists_all_products() {
        home = new HomePage(driver);
        home.printAllProducts();
        home.selectItem();
    }

    @Then("user adds any product to cart")
    public void user_adds_any_product_to_cart() {
        c = new AddCartPage(driver);
        c.clickCart();
    }

    @Then("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        c.checkoutButton();
    }

    @Then("user completes the checkout process")
    public void user_completes_the_checkout_process() {
        c.firstnameTextBox();
        c.lastnameTextbox();
        c.pincodeTextBox();
    }

    @Then("user places the order")
    public void user_places_the_order() {
        c.continueButton();
        c.finishButton();
    }

    @Then("user should see order success message")
    public void user_should_see_order_success_message() {
        String orderSuccessMsg = c.orderSuccess();
        System.out.println("---Verify success message----" + orderSuccessMsg);
        Assert.assertEquals(orderSuccessMsg, "Thank you for your order!");
       // Screenshot.takeScreenshot(Hooks.driver, "Order Successful");
    }

    @Then("user verifies order status")
    public void user_verifies_order_status() {
        String msgStatus = c.orderStatus();
        System.out.println("---Verify status message----" + msgStatus);
        Assert.assertEquals(msgStatus,
                "Your order has been dispatched, and will arrive just as fast as the pony can get there!");
    }

    @Then("user logs out successfully")
    public void user_logs_out_successfully() {
        c.logoutButton();
        loginPage = new LoginPage(driver);
        String actualUrl= loginPage.verifyCurrentUrl();
        System.out.println("ActualURL:" + actualUrl);
        String expectrdUrl = "https://www.saucedemo.com/";
        System.out.println("ExpectedURL:" + expectrdUrl);
        Assert.assertEquals(actualUrl, expectrdUrl);

    }
}
