package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D29HandlingAlert {


	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
      driver.get("https://omayo.blogspot.com/");          
      
      Alert alt;		//Reference of Alert interface
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 200)", "");
		
      //Click on ClickToGetAlert button and click on ok button
		
		driver.findElement(By.id("alert1")).click();
		alt = driver.switchTo().alert();	//Now alt holding the alert
		//System.out.println(alt.getText());
		Thread.sleep(5000);
		//alt.accept();	//clk on ok button	
		// Wait for the alert to be present
      
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
		
		 //Click on GetPrompt Button
		driver.findElement(By.id("prompt")).click();
       js.executeScript("arguments[0].click()", driver.findElement(By.id("prompt")));
		alt = driver.switchTo().alert();
		Thread.sleep(2000);
		alt.sendKeys("Zikki");
		Thread.sleep(2000);
		alt.accept(); //click on accept/ok button
		System.out.println(driver.findElement(By.id("getpromt")).getText());
       
		//	Click on GetConfirmation Button 
		//WebElement but3 = driver.findElement(By.id("confirm"));
		//js.executeScript("arguments[0].click()", but3);
		//alt = driver.switchTo().alert();
		//System.out.println(alt.getText());
		//alt.dismiss();					//Click on cancel button
		//System.out.println(driver.findElement(By.id("confirmResult")).getText());
		
		 driver.close();
	}

}
