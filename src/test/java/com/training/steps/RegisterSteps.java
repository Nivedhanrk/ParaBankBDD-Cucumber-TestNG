package com.training.steps;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.*;
import com.training.core.DriverFactory;
import com.training.pages.RegisterPage;
public class RegisterSteps {
   WebDriver driver = DriverFactory.getDriver();
   RegisterPage registerPage = new RegisterPage(driver);
   @When("user registers with valid details")
   public void register() {
       registerPage.registerUser();
   }
   @Then("registration should be successful")
   public void verifyRegistration() {
       Assert.assertTrue(driver.getPageSource().contains("Welcome"));
   }
}