package com.TestNGDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class A02PracticeTestAutomationLogin_DataProvider {
	WebDriver driver;
	String expUrl = "https://practicetestautomation.com/logged-in-successfully/",actUrl;
	
  @Test(dataProvider = "getData")
  public void f(String username, String password) {
	  loginToPracticeTestAutomation(username, password);
  }
	  
		public void loginToPracticeTestAutomation(String un, String ps) {
			driver.findElement(By.id("username")).clear();
			driver.findElement(By.id("username")).sendKeys(un);
			driver.findElement(By.id("password")).clear();
			driver.findElement(By.id("password")).sendKeys(ps);
			driver.findElement(By.xpath("//button[@id='submit']")).click();
			
			actUrl = driver.getCurrentUrl();
			
  }
  
		@AfterMethod
  public void afterMethod() {
	  if (driver.getCurrentUrl().contains("Logged In Successfully")) {
		  driver.findElement(By.linkText("Logout")).click();
			System.out.println("Test Case Pass");
		}
		else {
			System.out.println("Test Case Fail");
		}
	}

   @DataProvider
  public Object[][] getData() {
    return new Object[][] {
      new Object[] { "student", "Password123" },//Valid
      new Object[] {"student", "wrongPass"},//Invalid Credential
      new Object[] {"wrongPass", "Password123"},//Invalid Credential
    };
  }
  @BeforeTest
  public void beforeTest() {
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     
     driver.get("https://practicetestautomation.com/practice-test-login/");}
    
  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
