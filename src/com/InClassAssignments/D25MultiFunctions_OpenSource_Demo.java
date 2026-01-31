package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D25MultiFunctions_OpenSource_Demo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	   
		 // Enter  Username and password
		driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
	   
        // Login Button
	    //
        driver.findElement(By.xpath("//button[@type='submit']")).click();
	   
	    // Click on PIM	
	    wait.until(ExpectedConditions.elementToBeClickable(By.linkText("PIM"))).click();
	   
	    Thread.sleep(2000);
	   
	   // Click on +Add button
	   driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button")).click();
	
	 Thread.sleep(2000);
	
	 // Enter First,middle and last name
	   driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Amar");
	   driver.findElement(By.xpath("//input[@placeholder='Middle Name']")).sendKeys("Kumar");
	   driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Yadav");
	
	//Click on Create Login Details
	driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span")).click();
	 
	 //Enter UserName, Password 
	  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[3]/div/div[1]/div/div[2]/input")).sendKeys("amartest@gmail.com");
	  driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--focus']")).sendKeys("amar123@2025");
	
	  
	  //Password confirmation
	  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/input")).sendKeys("amar123@2025");
	  driver.findElement(By.xpath("//input[@type='password']")).sendKeys("amar123@2025");
	  //Click on save button
	   driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[1]")).click();
	Thread.sleep(2000);
	//Logout
	driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
    driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
	
	//Login using data provided 
    driver.findElement(By.name("username")).sendKeys("amartest@gmail.com");
	driver.findElement(By.name("password")).sendKeys("amar123@2025");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	
	
	//Display name of employee on logout link
	System.out.println("Message: " + driver.findElement(By.linkText("Logout")).getText());
	
	
	}

}
