package com.training.hooks;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import com.training.core.DriverFactory;
public class Hooks {
   WebDriver driver;
   @Before
   public void setUp() {
       driver = DriverFactory.getDriver();
       driver.manage().window().maximize();
       driver.get("https://parabank.parasoft.com/parabank/index.htm");
   }
   @After
   public void tearDown() {
       DriverFactory.quitDriver();
   }
}