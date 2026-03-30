package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utils.ConfigReader;


public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    @FindBy(xpath = "//input[contains(@id, 'username')]")
    WebElement username;

    @FindBy(xpath = "//input[contains(@id, 'password')]")
    WebElement password;

    @FindBy(xpath = "//button[contains(@type,'submit')]")
    WebElement loginBtn;

    public void openLoginPage() {
        String url = ConfigReader.getProperty("url");
        driver.get(url);
    }

    public void enterUsername(String user) {
//        System.out.println(driver.getPageSource());
        type(username, user);    }

    public void enterPassword(String pass) {
        type(password, pass);
    }

    public void clickLogin() {
        click(loginBtn);
    }

}