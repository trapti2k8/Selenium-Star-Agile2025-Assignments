package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D002LaunchReturnUrl {
  /*
   * 1. Enter user name as Trapti@gmail.com
   * 2. Enter the password trapti123
   * 3. Click on login button
   */
	public static void main(String[] args) {
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
		
	 driver.get ("https://www.amazon.com/");
		WebElement username = driver.findElement(By.name("Trapti"));
		driver.findElement(By.name("Trapti"));
		username.sendKeys("Trapti@gmail.com");
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("trapti123");
		WebElement loginBtn = driver.findElement(By.name("login"));
		loginBtn.click();
		driver.close();
	}


	}


