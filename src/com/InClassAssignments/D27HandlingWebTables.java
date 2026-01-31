package com.InClassAssignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class D27HandlingWebTables {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--headless");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.get("https://demoqa.com/webtables ");
		  
		// Display all header columns  
		  List<WebElement>coloumns = driver.findElements(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[3]/div[1]/div[2]/div/div/div"));
			System.out.println(" Header Coloumns");  
			
			for(WebElement td : coloumns)
				System.out.println(td.getText());
			
			//Click on Add button
			driver.findElement(By.xpath("//button[@id='addNewRecordButton']")).click();
		Thread.sleep(2000);
			// Enter all the data 	
			driver.findElement(By.id("firstName")).sendKeys("Raj");
			driver.findElement(By.id("lastName")).sendKeys("Kumar");
			driver.findElement(By.id("userEmail")).sendKeys("rtest@gmail.com");
			driver.findElement(By.id("age")).sendKeys("29");
			driver.findElement(By.id("salary")).sendKeys("30000");
			driver.findElement(By.id("department")).sendKeys("Legal");
			
			// Click on submit button
			driver.findElement(By.xpath("//button[@id='submit']")).click();
			System.out.println("Data entered successfully!");
			
			//Search the first name in First Name column
			driver.findElement(By.id("searchBox")).sendKeys("Raj");
			driver.findElement(By.id("basic-addon2")).click();
			
			//Click on delete button in the same row 
			driver.findElement(By.xpath("//*[name()='path' and contains(@d,'M864 256H7')]")).click();
			driver.close();
	}

}
