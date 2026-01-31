package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D03IdLocator {
	/*
	   * 1. Enter user name as student
	   * 2. Enter the password Password123
	   * 3. Click on login button
	   */

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get( "https://practicetestautomation.com/practice-test-login/");
		
       WebElement  userName = driver.findElement(By.id("username"));
       driver.findElement(By.id("username"));
       userName.sendKeys("student");
       
       WebElement password = driver.findElement(By.id("password"));
       driver.findElement(By.name("password"));
       password.sendKeys("Password123");
       //click submit//
       WebElement loginBtn = driver.findElement(By.id("submit"));
       loginBtn.click();
       
	}

}
