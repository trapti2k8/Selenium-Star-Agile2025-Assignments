package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D06ClassLocator {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    
	   
		WebElement userName = driver.findElement(By.className("inputtext _55r1 "));
		userName.sendKeys("test@gmail.com");

		WebElement password = driver.findElement(By.className("inputtext _55r1 "));
		password.sendKeys("123467890");
		WebElement loginBtn = driver.findElement(By.className("value=\"1\""));
		loginBtn.click();
	}

}
