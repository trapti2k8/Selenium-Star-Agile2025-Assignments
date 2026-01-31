package com.TestNGDemos;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D05AmazonAssignment {
	WebDriver driver;

	@Test(priority = 1)
	public void clickONBestSellers() {
		driver.findElement(By.partialLinkText("Best")).click();
	}

	@Test(priority = 2)
	public void clickOnTodaysDeal() {
		driver.findElement(By.partialLinkText("Deals")).click();
	}

	@Test(priority = 3)
	public void clickOnGiftCards() {
		driver.findElement(By.partialLinkText("Cards")).click();
	}

	@Test(priority = 4)
	public void clickOnPrime() {
		driver.findElement(By.partialLinkText("Prime")).click();
	}

	@BeforeMethod(alwaysRun = true)
	public void beforeMethod() {
		driver.get("https://www.amazon.nl/");
		System.out.println("Title: " + driver.getTitle());
	}

	@AfterMethod(alwaysRun = true)
	public void afterMethod() throws InterruptedException {
		Thread.sleep(2000);
		// Print home page Title
		System.out.println("Title: " + driver.getTitle());

	}

	@BeforeTest(alwaysRun = true)
	public void beforeTest() {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

																		
	}

	@AfterTest
	public void afterTest() {

		driver.close();
	}

}
