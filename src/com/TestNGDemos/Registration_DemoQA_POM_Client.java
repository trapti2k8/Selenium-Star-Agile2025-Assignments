package com.TestNGDemos;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Registration_DemoQA_POM_Client {

	WebDriver driver;
	DemoqaUtility r1;

	@Test
	public void registrationForm() throws InterruptedException {
		r1.enterName();
		r1.enterLastname();
		r1.enterUserEmail();
		r1.clickOnGender();
		r1.enterMobileNumber();
		r1.setBirthDate("12", "Jan", "2005");
		r1.enterSubjects("Hindi");
		r1.clickHobbies();
		r1.upLoadPicture();
		r1.enterCurrentAddress();
		r1.selectSateAndCity();
	}

	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/automation-practice-form");
		r1 = new DemoqaUtility(driver);
	}

	@AfterTest
	public void afterTest() {
		driver.close();
	}

}
