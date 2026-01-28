package com.training.steps;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.*;
import com.training.core.DriverFactory;
import com.training.pages.OpenAccountPage;
public class OpenAccountSteps {
   WebDriver driver = DriverFactory.getDriver();
   OpenAccountPage openAccountPage = new OpenAccountPage(driver);
   @When("user opens a new account")
   public void openAccount() {
       openAccountPage.openNewAccount();
   }
   @Then("account should be opened successfully")
   public void verifyAccount() {
       Assert.assertTrue(openAccountPage.isAccountOpened());
   }
}