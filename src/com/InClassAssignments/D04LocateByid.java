package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D04LocateByid {

	public static void main(String[] args) {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
       
		WebElement searchBox = driver.findElement(By.id ("gNO89b"));
		//search.sendKeys("Pattankodoli Yatra");
		//searchBox.sendKeys(Keys.Enter);
		searchBox.sendKeys("Pattankodoli Yatra", Keys.ENTER);
	}

}
