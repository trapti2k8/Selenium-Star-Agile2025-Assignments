package com.InClassAssignments;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D17Registration_DOB {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		
		 //Date 
		 // Wait until the dropdown is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dayDropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[1]")));
        WebElement monthDropdown = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[2]"));
        WebElement yearDropdown = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[3]"));
            
        

        // Create Select object
        Select selectDay = new Select(dayDropdown);
        Select selectmon = new Select(monthDropdown);
        Select selectyear = new Select(yearDropdown);

        // Select the value (multiple options)
        selectDay.selectByVisibleText("29");   // or
        // selectDay.selectByValue("29");
        // selectDay.selectByIndex(29);  // index starts at 0
 // Create Select object
        selectmon.selectByVisibleText("JAN"); 
        selectyear.selectByVisibleText("1979"); 
        // Verify the selected value
        
     // Get selected texts
        String day = selectDay.getFirstSelectedOption().getText();
        String month = selectmon.getFirstSelectedOption().getText();
        String year = selectyear.getFirstSelectedOption().getText();

        // ✅ Print final output in one line
        System.out.println("My Birth Date is : " + day + " " + month + " " + year);
        driver.close();
	
	
	}

}


	


