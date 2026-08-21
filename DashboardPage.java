package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashboardPage {
	public WebDriver driver;
	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		
	}
	public String loggedIn() {
		WebElement loginText = driver.findElement(By.xpath("//a[contains(.,'Logged in as')]"));
		return loginText.getText();
	}

}
