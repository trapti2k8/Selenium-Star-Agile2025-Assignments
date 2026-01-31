package com.InClassAssignments;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class D13RediffRegisterBy_RelativeXpath {
		
			public static void main(String[] args) {
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
				//Full name Nikki Sharma//
				driver.findElement(By.xpath("//input[@name='fullname']")).sendKeys("Nikki Sharma");
			     
				// create login id
				driver.findElement(By.xpath("//input[@name='login']")).sendKeys("snikki@123");
				//Set password//
				driver.findElement(By.xpath("//input[@name='passwd']")).sendKeys("tune2025");
		      
				// Retype password//
				driver.findElement(By.xpath("//input[@name='confirm_passwd']")).sendKeys("tune2025");
				
				//Fill email id
				 driver.findElement(By.xpath("//input[@name='altemail']")).sendKeys("snikki@gmail.com");
				
				 //Fill mobile number
				 driver.findElement(By.xpath("//input[@name=mobno")).sendKeys("678954321");
				
				driver.findElement(By.xpath("//button[@id='submit']")).click();
				driver.close();
	}

}
