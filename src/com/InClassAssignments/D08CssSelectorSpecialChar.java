package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D08CssSelectorSpecialChar {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		WebElement userName = driver.findElement(By.cssSelector("input[name^=name]"));
				userName.sendKeys("Nikki Sharma");
		
		WebElement id = driver.findElement(By.cssSelector("input[name^=login]"));
		id.sendKeys("snikki@123");
		
		WebElement password = driver.findElement(By.cssSelector("input[name^=passwd]"));
		password.sendKeys("tune2025");
      
		WebElement repassword = driver.findElement(By.cssSelector("input[name^=confirm_passwd] "));
		repassword.sendKeys("tune2025");
		
		WebElement email = driver.findElement(By.cssSelector("input[name^=altemail]"));
		email.sendKeys("snikki@gmail.com");
				//mobile number
		WebElement phonenumber = driver.findElement(By.cssSelector("input[name^=mobno]"));
		phonenumber.sendKeys("678954321");
		
		WebElement loginBtn = driver.findElement(By.cssSelector("input[id^=Register]"));
		loginBtn.click();
		
	}

}
