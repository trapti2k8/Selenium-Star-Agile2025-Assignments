package com.InClassAssignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class D01PageSource {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://practicetestautomation.com/practice-test-login/");

		String getPageSource = driver.getPageSource();
		// Print the first 500 character of page source for readablity //

		System.out.println(getPageSource.substring(0, 500));

		driver.close();
	}

}
