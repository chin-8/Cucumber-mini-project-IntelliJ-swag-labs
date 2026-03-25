package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import org.testng.Assert;
import utils.ExplicitWait;

import static utils.BaseTest.prop;

public class LoginPage {

    WebDriver driver;
    ExplicitWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new ExplicitWait(driver);
    }

    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginBtn;

    @FindBy(xpath = "//h3[@data-test='error']")
    WebElement errorMessage;

    @FindBy(xpath = "//div[contains(text(), 'Swag Labs')]")
    WebElement verifyTitle;

    public void multipleUsername(String uname) {
        wait.waitForVisibility(username);
        username.clear();
        username.sendKeys(uname);
        System.out.println("Entered Username : " + username);

    }

    public void validUsername() {
        username.sendKeys(prop.getProperty("validUsername"));
        System.out.println("Username Entered : " + username.getAttribute("value"));
    }

    public void validPassword() {
        password.clear();
        password.sendKeys(prop.getProperty("correctPassword"));
        System.out.println("Correct Password Entered : " + password.getAttribute("value"));

    }

    public void clickLogin() {

        loginBtn.click();
    }

    public String verifyErrorMessage() {
        return errorMessage.getText();
    }

    public String verifyCurrentUrl() {
        return driver.getCurrentUrl();

    }

    public String verifyTitle() {
        return verifyTitle.getText();

    }

    public String verifyHomePageURL() {

        return driver.getCurrentUrl();

    }

    public void wrongPassWord() {
        password.sendKeys(prop.getProperty("wrongPassword"));
        System.out.println("Wrong Password Entered : " + password.getAttribute("value"));

    }


}
