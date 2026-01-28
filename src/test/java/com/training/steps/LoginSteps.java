package com.training.steps;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.training.core.DriverFactory;
import com.training.pages.LoginPage;
public class LoginSteps {
   WebDriver driver = DriverFactory.getDriver();
   LoginPage loginPage = new LoginPage(driver);
   @When("user logs in with {string} and {string}")
   public void user_logs_in_with_and(String username, String password) {
       loginPage.login(username, password);
   }
   @Then("login should be successful")
   public void login_should_be_successful() {
       Assert.assertTrue(
           driver.getPageSource().contains("Accounts Overview"),
           "Login failed: Accounts Overview not displayed"
       );
   }
}