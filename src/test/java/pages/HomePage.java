package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ExplicitWait;

import java.util.List;

public class HomePage {

    WebDriver driver;
    ExplicitWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new ExplicitWait(driver);
    }

    @FindBy(className = "inventory_item_name")
    List<WebElement> products;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement item;

    public void printAllProducts() {
        int i =1;
        for (WebElement p : products) {
            System.out.println(" Product Name : " + i++  + ": " + p.getText());
        }
        int totalProducts = products.size();
        System.out.println("Total Products:" + totalProducts);
        int addedProducts = 1;
        int remainingProducts = totalProducts-addedProducts;
        System.out.println("Remaining Products:" + remainingProducts);

    }

    public void selectItem() {
        item.click();
    }

}
