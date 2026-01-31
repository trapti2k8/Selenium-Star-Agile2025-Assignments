package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D10LocateByXPath_Absolute {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		//Absoulte Xpaths//
		  driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("student");
		  driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Password123");
		  driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
         driver.close();
	}

}
