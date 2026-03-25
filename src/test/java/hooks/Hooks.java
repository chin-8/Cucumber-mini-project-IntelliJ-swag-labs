package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;
import utils.BaseTest;

public class Hooks extends BaseTest {

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
    private static final ThreadLocal<Scenario> tlScenario = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return tlDriver.get();
    }
    public static Scenario getScenario() {
        return tlScenario.get();
    }


    @Before
    public void setUp(Scenario scenario) {
        loadProperties();
        launchBrowser();
        tlDriver.set(driver);
        tlScenario.set(scenario);
    }

    @After
    public void teardown(Scenario scenario) {
        WebDriver driver = tlDriver.get();

        if (driver != null) {
            try {
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", scenario.getName());

                String statusFolder = scenario.isFailed() ? "FAIL" : "PASS";
                utils.Screenshot.capture(driver, statusFolder, scenario.getName());
            } catch (Throwable t) {
            } finally {

                if (driver != null) driver.quit();
                tlDriver.remove();
                tlScenario.remove();

            }
        }
    }
}







