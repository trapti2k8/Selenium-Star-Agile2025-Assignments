package com.InClassAssignments;

import java.time.Duration;
import org.openqa.selenium.TimeoutException;  

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class D14FaceBookLogin {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");
		//Wait for the cookie popup to appear
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		try {
		    WebElement acceptCookiesBtn = wait.until(
		        ExpectedConditions.elementToBeClickable(By.id("acceptCookies"))  // use correct locator
		    );
		    acceptCookiesBtn.click();
		    System.out.println("Cookies popup accepted successfully.");
		}  catch (TimeoutException e) {
		    System.out.println("No cookies popup appeared.");
		}

		 driver.findElement(By.name("email")).sendKeys("test@gmail.com");
	     driver.findElement(By.name("pass")).sendKeys("test@123");
	     driver.findElement(By.name("login")).click();
	     
	  driver.close();
	}

}
