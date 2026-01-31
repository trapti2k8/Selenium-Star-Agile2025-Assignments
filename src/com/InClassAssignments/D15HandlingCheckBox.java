package com.InClassAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D15HandlingCheckBox {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(" https://echoecho.com/htmlforms09.htm");
		WebElement chkBox = driver.findElement(By.name("option1"));
	
		System.out.println("Before...");
		System.out.println("Selected: " + chkBox.isSelected());
		System.out.println("Enabled : " + chkBox.isEnabled());
		System.out.println("Visible : " + chkBox.isDisplayed());
		
		 if (!chkBox.isSelected() && chkBox.isEnabled()) {
	            chkBox.click();
	        }
		
		System.out.println("\nAfter...");
		System.out.println("Selected: " + chkBox.isSelected());
		System.out.println("Enabled : " + chkBox.isEnabled());
		System.out.println("Visible : " + chkBox.isDisplayed());
		//driver.close();

	}

}
