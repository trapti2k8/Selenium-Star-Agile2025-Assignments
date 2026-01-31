package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class D31HandlingPhotoUpload {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
      driver.get("https://sampleapp.tricentis.com/101/index.php");          
       
          //Click on Automobile
      driver.findElement(By.name("Navigation Automobile")).click();
      
      //Click on Insured data
      driver.findElement(By.name("Enter Insurant Data")).click();
      //	Upload your picture
      driver.findElement(By.id("open")).click();
      driver.findElement(By.id("Picture")).sendKeys("C:\\Users\\HP\\Pictures\\Camera Roll,WIN_20220925_19_12_56_Pro.jpg");
      driver.findElement(By.id("Open")).click();
     // driver.close();
      
      
      
	}

}
