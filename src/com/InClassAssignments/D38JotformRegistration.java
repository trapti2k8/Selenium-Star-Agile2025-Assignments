package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D38JotformRegistration {

	public static void main(String[] args) throws TimeoutException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().deleteAllCookies();
		  
      driver.get("https://www.jotform.com/form-templates/exam-registration-form");   
	
         // Wait the cookie popup to appear
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

      WebElement acceptCookiesBtn = wait.until(
	      ExpectedConditions.elementToBeClickable(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll"))  // use correct locator
	  );
	  acceptCookiesBtn.click();
	  System.out.println("Cookies popup accepted successfully.");
	  
	  

      // Switch to iframe containing the form
      WebElement formFrame = wait.until(ExpectedConditions.presenceOfElementLocated(
              By.cssSelector("iframe[title='Exam Registration Form']")));
      driver.switchTo().frame(formFrame);
      System.out.println("Switched into form iframe.");

      // Fill form fields
      driver.findElement(By.id("first_9")).sendKeys("Raj");
      driver.findElement(By.id("last_9")).sendKeys("Kumar");
      driver.findElement(By.id("input_10")).sendKeys("12346789");
      driver.findElement(By.id("input_3")).sendKeys("A1");

      System.out.println("Form fields filled successfully.");
	driver.close();
	
	}

}


