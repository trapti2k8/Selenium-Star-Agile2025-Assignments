package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D05LocateByName {
/*
 * 1. Enter user name as test@gmail.com
 * 2.Enter  password as 1326376789
 * 3, click on login button
 */
	public static void main(String[] args) {
		
			WebDriver driver = new ChromeDriver();
			//Launch the black browser window
			driver.manage().window().maximize();
			driver.get("http://www.facebook.com/");
			WebElement username = driver.findElement(By.name("email"));
			driver.findElement(By.name ("email"));
      username.sendKeys("test@gmail.com");
      WebElement password = driver.findElement(By.name("pass"));
      password.sendKeys("123467890");
      WebElement loginBtn = driver.findElement(By.name("login"));
     loginBtn.click();
	}

}
