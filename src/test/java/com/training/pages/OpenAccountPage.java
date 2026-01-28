package com.training.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class OpenAccountPage {
   WebDriver driver;
   public OpenAccountPage(WebDriver driver) {
       this.driver = driver;
   }
   public void openNewAccount() {
       driver.findElement(By.linkText("Open New Account")).click();
       driver.findElement(By.xpath("//input[@value='Open New Account']")).click();
   }
   public boolean isAccountOpened() {
       return driver.getPageSource().contains("Account Opened!");
   }
}