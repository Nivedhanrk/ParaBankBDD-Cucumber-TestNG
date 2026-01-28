package com.training.steps;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.training.core.DriverFactory;
import com.training.pages.TransferFundsPage;
public class TransferFundsSteps {
   WebDriver driver = DriverFactory.getDriver();
   TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
   @When("user transfers {string}")
   public void user_transfers(String amount) {
       transferFundsPage.transferFunds(amount);
   }
   @Then("fund transfer should be successful")
   public void fund_transfer_should_be_successful() {
       Assert.assertTrue(
           transferFundsPage.isTransferSuccessful(),
           "Fund transfer failed: confirmation message not found"
       );
   }
}