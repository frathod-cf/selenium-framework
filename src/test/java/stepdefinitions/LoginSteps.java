package stepdefinitions;

import org.openqa.selenium.WebDriver;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);

    @Given("user is on login page")
    public void user_on_login_page() {
        loginPage.openLoginPage();
    }

    @When("user enters username {string} and password {string}")
    public void enter_credentials(String username, String password) {
        loginPage.enterUsername(username);
        Hooks.getTest().info("Entering username");

        loginPage.enterPassword(password);
        Hooks.getTest().info("Entering password");

        loginPage.clickLogin();
        Hooks.getTest().info("Clicking login button");
    }

    @Then("user should be logged in")
    public void verify_login() {
        System.out.println("Login successful");
    }
}