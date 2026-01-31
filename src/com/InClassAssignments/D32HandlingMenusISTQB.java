package com.InClassAssignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D32HandlingMenusISTQB {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
      driver.get("https://istqb.in/");          
       
      List<WebElement>menus = driver.findElements(By.id("sp-menu"));
		System.out.println("Total Menus: " + menus.size());
		
		for(WebElement m : menus)
			System.out.println(m.getText());
		
		//driver.close();
		
		
		
		
		
		
		
		
	}

}
