package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D12XpathLocator_RelativeXpath {

	public static void main(String[] args) {

		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		//Relative  Xpaths//
		  driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
		  driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
		  driver.findElement(By.xpath("//button[@id='submit']")).click();
         driver.close();

	}

}
