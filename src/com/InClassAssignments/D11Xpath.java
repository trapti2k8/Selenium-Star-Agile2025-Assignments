package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D11Xpath {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://practicetestautomation.com/practice-test-login/");
		//Absoulte Xpaths//
		  driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("student");
		  driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Password234");
		  driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		
		 
		String errMsg = driver.findElement(By.xpath("//*[@id=\"modern-store-modified\"]")).getText();
		System.out.println("Error Message: " + errMsg);
		
		if(errMsg.equals("Invalid Username/Password"))
			System.out.println("Test case pass");
		else
			System.out.println("Test case fail");
		
		//System.out.println("Error Message: " + driver.findElement(By.id("lblMsg")).getText());
		driver.close();
		
		
		
	}

}
