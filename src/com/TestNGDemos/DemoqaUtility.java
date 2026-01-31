package com.TestNGDemos;

import java.time.Duration;
import java.time.Month;
import java.time.MonthDay;
import java.time.Year;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoqaUtility {
	WebDriver driver;
	public DemoqaUtility(WebDriver driver) {
		this.driver = driver;
	}

	public void enterName() {
		driver.findElement(By.id("firstName")).sendKeys("Raj");
	}
	public void enterLastname() {
		driver.findElement(By.id("lastName")).sendKeys("Kumar");
	}

	public void enterUserEmail() {
		driver.findElement(By.id("userEmail")).sendKeys("rktest@gmail.com"); 
	}

	public void clickOnGender() {
		WebElement gnMale = driver.findElement(By.xpath("//label[@for='gender-radio-1']"));
		gnMale.click();

	} 
	public void enterMobileNumber() {
		driver.findElement(By.id("userNumber")).sendKeys("9876556789"); 
	}

	public void setBirthDate(String day, String month, String year) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 200)", "");

		// Click the date input to open the datepicker
		WebElement dateInput = driver.findElement(By.id("dateOfBirthInput"));
		driver.findElement(By.id("dateOfBirthInput")).sendKeys(Keys.CONTROL + "A");
		driver.findElement(By.id("dateOfBirthInput")).sendKeys("12 Jan 2005", Keys.ENTER);
}
	public  void enterSubjects(String  subjects) throws InterruptedException {
		//Mutiple  selection (subjects)
		WebElement subjectsDropdownList = driver.findElement(By.id("subjectsContainer")).findElement(By.tagName("Input"));
		//Select multiSelectSubjects = new Select(subjectsDropdownList);
		subjectsDropdownList.click();
		Thread.sleep(1000);
		subjectsDropdownList.sendKeys(subjects);	
		Thread.sleep(1000);
		subjectsDropdownList.sendKeys(Keys.ARROW_DOWN);
		subjectsDropdownList.sendKeys(Keys.ENTER);
    	//driver.findElement(By.xpath("//*[@id=\"subjectsContainer\"]/div/div[1]/div[1]/div[1]")).click();
		//driver.findElement(By.xpath("//*[@id=\"subjectsContainer\"]/div/div[1]/div[2]/div[1]")).click();
				 
	}  
	public void clickHobbies() {
		WebElement hbMusic = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-3']"));
		hbMusic.click();
		
	} 
	public void upLoadPicture() {

		driver.findElement(By.id("uploadPicture")).sendKeys("C:\\Users\\HP\\Pictures\\Camera Roll\\WIN_20220429_09_15_09_Pro.jpg");
	} 

	public void enterCurrentAddress() {
		driver.findElement(By.id("currentAddress")).sendKeys("510-A,Vijay Nagar"); 
	}
	public void selectSateAndCity() {
    WebElement stateDropdown = driver.findElement(By.xpath("//*[@id=\"state\"]/div/div[1]"));
	 stateDropdown.sendKeys(Keys.ENTER);
	driver.findElement(By.xpath("//*[@id=\"state\"]/div[1]/div[1]/div[1]")).click();
	
	WebElement cityDropdown =	driver.findElement(By.xpath("//*[@id=\"city\"]/div/div[1]"));
	cityDropdown.sendKeys(Keys.ENTER);
	driver.findElement(By.xpath("//div[@id='stateCity-wrapper']/following-sibling::div[1]")).click();
		
		
	}

	public void clickOnSubmit() {
		driver.findElement(By.xpath("//button[@id='submit']")).click();
	} 

}



