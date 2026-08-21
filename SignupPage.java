package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SignupPage {
	public WebDriver driver;
	
	public SignupPage(WebDriver driver) {
		this.driver = driver;
	}
	public void enterName(String name) 
	{
		WebElement reg_name = driver.findElement(By.xpath("//input[@placeholder='Name']"));
		reg_name.sendKeys(name);
	}
	public void enterEmail(String email)
	{
	
		WebElement reg_email = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
		reg_email.sendKeys(email);
	}
	public void clickReg() 
	{
	
		WebElement reg_button = driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]"));
		
		
		reg_button.click();
	}
	
}
