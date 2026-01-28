package com.training.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LoginPage {
   WebDriver driver;
   By username = By.name("username");
   By password = By.name("password");
   By loginBtn = By.xpath("//input[@value='Log In']");
   public LoginPage(WebDriver driver) {
       this.driver = driver;
   }
   public void login(String user, String pass) {
       driver.findElement(username).sendKeys(user);
       driver.findElement(password).sendKeys(pass);
       driver.findElement(loginBtn).click();
   }
}