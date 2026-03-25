package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import utils.Screenshot;

import static utils.BaseTest.driver;
import static utils.BaseTest.prop;

public class Test03_InvalidPassword {
    LoginPage loginPage;


    @When("user enters username validUsername")
    public void user_enters_username_valid_username() {
        loginPage = new LoginPage(driver);
        loginPage.validUsername();
    }

    @When("user enters invalid password from config")
    public void user_enters_invalid_password_from_config() {
        loginPage.wrongPassWord();
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        String actual = loginPage.verifyErrorMessage();
        System.out.println("Actual:" + actual);
        String expected = "Epic sadface: Username and password do not match any user in this service";
        System.out.println("Expected:" + expected);
        Assert.assertEquals(actual, expected);
    }


    @Then("user should remain on login page")
    public void user_should_remain_on_login_page() {
        String actualUrl = loginPage.verifyCurrentUrl();
        System.out.println("ActualURL:" + actualUrl);
        String expectrdUrl = "https://www.saucedemo.com/";
        System.out.println("ExpectedURL:" + expectrdUrl);
        Assert.assertEquals(actualUrl, expectrdUrl);


    }
}
