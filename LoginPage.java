package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver= driver;
		
	}
	public void enterEmail(String email) {
		WebElement log_mail = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
		log_mail.sendKeys(email);
	}
	public void enterPassword(String password) {
		WebElement log_password = driver.findElement(By.xpath("//input[@data-qa='login-password']"));
	log_password.sendKeys(password);
}
     public void clickLog() {
		
    	 WebElement log_button = driver.findElement(By.xpath("//button[@data-qa='login-button']"));
         log_button.click();
		
	}
	

}
