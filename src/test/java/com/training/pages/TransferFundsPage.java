package com.training.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TransferFundsPage {
   WebDriver driver;
   public TransferFundsPage(WebDriver driver) {
       this.driver = driver;
   }
   public void transferFunds(String amount) {
       driver.findElement(By.linkText("Transfer Funds")).click();
       driver.findElement(By.id("amount")).sendKeys(amount);
       driver.findElement(By.xpath("//input[@value='Transfer']")).click();
   }
   public boolean isTransferSuccessful() {
       return driver.getPageSource().contains("Transfer Complete!");
   }
}