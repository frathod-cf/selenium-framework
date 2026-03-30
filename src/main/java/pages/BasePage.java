package pages;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected Logger logger = LogManager.getLogger(this.getClass());

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public WebElement waitForVisibility(WebElement element) {
        logger.info("Waiting for element visibility: " + element);
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void click(WebElement element) {
        logger.info("Clicking element: " + element);
        waitForVisibility(element).click();
    }

    public void type(WebElement element, String text) {
        logger.info("Typing text: " + text);
        WebElement el = waitForVisibility(element);
        el.clear();
        el.sendKeys(text);
    }

    public String getText(WebElement element) {
        logger.info("Getting text from element");
        return waitForVisibility(element).getText();
    }
}