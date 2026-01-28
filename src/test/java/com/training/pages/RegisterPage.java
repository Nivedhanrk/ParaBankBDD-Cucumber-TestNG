package com.training.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class RegisterPage {
   WebDriver driver;
   public RegisterPage(WebDriver driver) {
       this.driver = driver;
   }
   public void registerUser() {
       // Generate UNIQUE username every time
       String uniqueUsername = "user" + System.currentTimeMillis();
       driver.findElement(By.linkText("Register")).click();
       driver.findElement(By.id("customer.firstName")).sendKeys("Test");
       driver.findElement(By.id("customer.lastName")).sendKeys("User");
       driver.findElement(By.id("customer.address.street")).sendKeys("Hyderabad");
       driver.findElement(By.id("customer.address.city")).sendKeys("Hyderabad");
       driver.findElement(By.id("customer.address.state")).sendKeys("TS");
       driver.findElement(By.id("customer.address.zipCode")).sendKeys("500001");
       driver.findElement(By.id("customer.phoneNumber")).sendKeys("9999999999");
       driver.findElement(By.id("customer.ssn")).sendKeys("1234");
       driver.findElement(By.id("customer.username")).sendKeys(uniqueUsername);
       driver.findElement(By.id("customer.password")).sendKeys("password");
       driver.findElement(By.id("repeatedPassword")).sendKeys("password");
       driver.findElement(By.xpath("//input[@value='Register']")).click();
   }
}