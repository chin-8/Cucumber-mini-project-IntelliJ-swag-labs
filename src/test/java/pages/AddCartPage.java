package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.ExplicitWait;

import static utils.BaseTest.prop;

public class AddCartPage {

    WebDriver driver;
    ExplicitWait wait;

    public AddCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new ExplicitWait(driver);
    }

    @FindBy(className = "shopping_cart_link")
    WebElement cart;

    @FindBy(id = "checkout")
    WebElement chectoutBtn;

    @FindBy(id = "first-name")
    WebElement firstName;

    @FindBy(id = "last-name")
    WebElement lastName;

    @FindBy(id = "postal-code")
    WebElement postalCode;

    @FindBy(id = "continue")
    WebElement con;

    @FindBy(id = "finish")
    WebElement fin;

    @FindBy(className = "complete-header")
    WebElement orderSuccessMsg;

    @FindBy(className = "complete-text")
    WebElement orderStatusMsg;

    @FindBy(id = "react-burger-menu-btn")
    WebElement menu;

    @FindBy(id = "logout_sidebar_link")
    WebElement logoutBtn;

    public void clickCart() {
        cart.click();
    }

    public void checkoutButton() {
        chectoutBtn.click();
    }

    public void firstnameTextBox() {
        firstName.sendKeys(prop.getProperty("firstname"));
    }

    public void lastnameTextbox() {
        lastName.sendKeys(prop.getProperty("lastname"));
    }

    public void pincodeTextBox() {
        postalCode.sendKeys(prop.getProperty("postalcode"));
    }

    public void continueButton() {
        con.click();
    }

    public void finishButton() {
        fin.click();
    }

    public String orderSuccess() {
        return orderSuccessMsg.getText();
    }

    public String orderStatus() {
        return orderStatusMsg.getText();
   }

    public void logoutButton() {
        menu.click();
        wait.waitForVisibility(logoutBtn);
        boolean status = logoutBtn.isDisplayed();
        System.out.println("Logout Button Displayed:" + status);
        Assert.assertTrue(status);
        logoutBtn.click();


    }

}
