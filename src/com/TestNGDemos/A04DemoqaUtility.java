package com.TestNGDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;

public class A04DemoqaUtility {
	WebDriver driver;
	@FindBy (id  = "firstName") WebElement firstName;
	@FindBy (id  = "lastName") WebElement lastName;
	@FindBy (id  = "userName") WebElement userName;
	@FindBy (xpath  = "//label[@for='gender-radio-1']") WebElement gnamale;
	@FindBy (id  = "userMobileNumber") WebElement userMobileNumber;
	@FindBy (id  = "dateOfBirthInput") WebElement dateInput;
	@FindBy (xpath = "//*[@id=\"subjectsContainer\"]/div/div[1]") WebElement subjectsDropdown;
	@FindBy (xpath = "//label[@for='hobbies-checkbox-3']") WebElement hbMusic;
	@FindBy (id  = "uploadPicture") WebElement uploadPicture;
	@FindBy (id  = "currentAddress") WebElement currentAddress ;
	@FindBy (id  = "state") WebElement stateDropdown;
	@FindBy (id  = "Select City") WebElement cityDropdown;
	

	   public void f() {
	    this.driver = driver;
		PageFactory.initElements(driver, this);
	   }
		
		//Fill text field
	   public void enterFirstName(String fn) {
	        firstName.sendKeys(fn);
	    }

	    public void enterLastName(String ln) {
	        lastName.sendKeys(ln);
	    }

	    public void enterUserEmail(String em) {
	     // useremail.sendKeys(em);
	    }

	    public void enterUserNumber(String number) {
	        userMobileNumber.sendKeys(number);
	    }

	    public void enterCurrentAddress(String address) {
	        currentAddress.sendKeys(address);
	    }

	    // Dynamic gender selection: "1"=Male, "2"=Female, "3"=Other
	    public void clickOnGender(String genderNumber) {
	        WebElement genderElement = driver.findElement(
	            By.xpath("//label[@for='gender-radio-" + genderNumber + "']")
	        );
	        genderElement.click();
	    }

	    // Set date of birth
	    public void setDateOfBirth(String date) {
	        dateInput.click();
	        dateInput.sendKeys(Keys.CONTROL + "A");
	        dateInput.sendKeys(date, Keys.ENTER);
	    }

	     // Click Hobbies (Music)
	    public void clickHobbiesMusic() {
	        hbMusic.click();
	    }
	    // Upload picture
	    public void uploadPicture(String filePath) {
	        uploadPicture.sendKeys(filePath);
	    }

	    // Select state (using Select class)
	    public void selectState(String stateName) {
	        Select stateSelect = new Select(stateDropdown);
	        stateSelect.selectByVisibleText(stateName);
	    }
}

