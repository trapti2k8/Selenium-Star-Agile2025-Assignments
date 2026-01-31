package com.InClassAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class D33HandlingSilder {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
      driver.get("https://www.fitpeo.com/");          
        WebElement slider = driver.findElement(By.xpath("//*[@id=\"main\"]/div[1]/div[1]/div[1]/div[3]"));
    
        Actions act = new Actions(driver);
        act.clickAndHold(slider).moveByOffset(200, 0).release().perform();
        
	}

}
