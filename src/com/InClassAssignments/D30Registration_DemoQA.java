package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D30Registration_DemoQA {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
           driver.get("https://demoqa.com/automation-practice-form#google_vignette");
	//Enter name,Last name and email
	driver.findElement(By.id("firstName")).sendKeys("Raj");
	driver.findElement(By.id("lastName")).sendKeys("Sharma");
	driver.findElement(By.id("userEmail")).sendKeys("rstest@gmail.com");
	//Handle radio button
	WebElement gnFemale = driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/form/div[3]/div[2]/div[2]/label"));
	gnFemale.click();
	//Enter mobile number
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/form/div[4]/div[2]/input")).sendKeys("9893228224");
	//Date of birth
	 // Wait until the drop down is visible
      WebElement dayDropdown = wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"dateOfBirthInput\"]")));
       driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[2]/div[5]/div[7]")).click();     
      WebElement monthDropdown = driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[1]/div[2]/div[1]/select"));
      driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[1]/div[1]")).click();
      WebElement yearDropdown = driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[1]/div[2]/div[2]/select"));
	  driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[2]")).click();
       
	
	
	
	
	
	}

}
