package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D36Asana_Login {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
      driver.get("https://asana.com/");          
       driver.findElement(By.xpath("//span[normalize-space()='Log In']")).click();
	driver.findElement(By.name("login")).click();
	
	Alert alt;		//Reference of Alert interface
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0, 200)", "");
	//Handle alert button
	driver.findElement(By.id("onetrust-accept-btn-handler")).click();
	alt = driver.switchTo().alert();	//Now alt holding the alert
	System.out.println(alt.getText());
	Thread.sleep(2000);
	alt.accept();	//clk on ok button	
	
	driver.findElement(By.xpath("//input[@id='lui_30']")).sendKeys("test@gmail.com");
	//Signup with email
	driver.findElement(By.id("Login-appRoot")).click();
	
	
	driver.close();
	
	}

}
