package com.TestNGDemos;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;
import org.testng.annotations.BeforeTest;



public class D02Pom_Login_Client {
	WebDriver driver;
	D03LoginUtility r1;
	@Test
	public void login() {
		r1.enterUsername("student");
		r1.enterPassword("Password123");
		r1.clickOnSubmitButton();
	}
	@BeforeTest
	public void beforeTest() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://practicetestautomation.com/practice-test-login/");
		r1 = new D03LoginUtility(driver);
	}
	
	@AfterTest
	public void afterTest() {
		driver.close();
  }
}
