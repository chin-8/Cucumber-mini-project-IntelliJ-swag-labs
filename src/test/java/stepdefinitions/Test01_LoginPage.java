package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.PendingException;
import org.testng.Assert;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.ExtentManager;


import static utils.BaseTest.driver;
import static utils.BaseTest.prop;


public class Test01_LoginPage {

    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.get(prop.getProperty("url"));
    }

    @Then("login page should be displayed with title")
    public void loginPageShouldBeDisplayedWithTitle() {
        loginPage = new LoginPage(driver);
        String actual = loginPage.verifyTitle();
        String expected = "Swag Labs";
        Assert.assertEquals(actual, expected);
        System.out.println("successfully Verified the login page with title.");


    }

    @When("user enters username {string}")
    public void enter_username(String username) {
        loginPage.multipleUsername(username);

    }

    @When("user enters password")
    public void enter_password() {

        loginPage.validPassword();
    }

    @When("user clicks login button")
    public void click_login() {
        loginPage.clickLogin();

    }

    @Then("user should be redirected to home page")
    public void verify_home_page() {
        String url = loginPage.verifyHomePageURL();
        Assert.assertTrue(url.contains("inventory"));
        System.out.println("CURRENT URL:" + url);

    }


}