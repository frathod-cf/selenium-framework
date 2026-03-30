package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverFactory;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class Hooks {

    static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    WebDriver driver;

    @Before
    public void setup(Scenario scenario) {

        driver = DriverFactory.initDriver();

        ExtentTest extentTest = extent.createTest(scenario.getName());
        test.set(extentTest);

        getTest().info("Starting scenario: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {

        if (getTest() == null) {
			return;
		}

        if (scenario.isFailed()) {

            getTest().fail("Test Failed: " + scenario.getName());

            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());

            String path = ScreenshotUtil.captureScreenshot(driver, scenario.getName());

            try {
                getTest().addScreenCaptureFromPath(path);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            getTest().pass("Test Passed");
        }

        if (driver != null) {
            try {
                Thread.sleep(10000); // waits 10 seconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }

    public static ExtentTest getTest() {
        if (test.get() == null) {
            throw new RuntimeException("ExtentTest not initialized. Check Hooks.");
        }
        return test.get();
    }

    @AfterAll
    public static void flushReport() {
        extent.flush();
    }
}