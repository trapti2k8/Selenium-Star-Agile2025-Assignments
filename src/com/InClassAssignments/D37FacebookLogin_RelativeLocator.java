package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D37FacebookLogin_RelativeLocator {

	public static void main(String[] args) throws TimeoutException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		
        
      driver.findElement(RelativeLocator.with(By.tagName("username")).above(By.id("\"Password\""))).sendKeys("Admin");
      driver.findElement(RelativeLocator.with(By.tagName("password")).below(By.id("\"Email or phone number\""))).sendKeys("admin123@25");
      driver.findElement(RelativeLocator.with(By.tagName("submit")).below(By.id("\\\"Password\\\""))).click();
      
      
      driver.close();
	}

}
