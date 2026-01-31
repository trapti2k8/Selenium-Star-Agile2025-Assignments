package com.InClassAssignments;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D26HandlingTables_Rediff {

	public static void main(String[] args, WebElement[] currentprice) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
      driver.get("https://www.rediff.com/ ");          
      
      //Click on money link
      driver.findElement(By.linkText("Money")).click();
     
      //Click on  Gainers link
      driver.findElement(By.linkText("Gainers")).click();
     
      //Display title of all the headers
      List<WebElement>headers = driver.findElements(By.xpath("//table[@class='dataTable']//th"));
		System.out.println("Table headers");
		
		for(WebElement th : headers)
			System.out.println(th.getText());
		
		//	Display total no of rows
		List<WebElement>rows = driver.findElements(By.xpath("//table[@class='dataTable']//tbody//tr"));
		System.out.println("Total Rows: " + rows.size());
     
		//Display any row randomly
		Random rnd = new Random();
		int i = rnd.nextInt(rows.size()-1);
		System.out.println(rows.get(i).getText());
		System.out.println(driver.findElement(By.xpath("//*[@id=\\\"leftcontainer\\\"]/table/tbody/tr[6]/td"+ (i+1) +"]")).getText());
		
		//Display list of all the companies (Company name only)
		List<WebElement>coloumns=driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr/td"));
		System.out.println("Company Coloumns");
		
		for(WebElement td : coloumns)
			System.out.println(td.getText());
		
	
	 driver.close();

			
			
			
			
			
			
			
			
      
	}

}
