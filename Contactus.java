package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Contactus {
    WebDriver driver = new ChromeDriver();
//	public Contactus(WebDriver driver) 
//	{
//	  this.driver=driver;
//	}
    @Test(priority = 1)
    public void initalize() {
    	driver.get("https://automationexercise.com/");
    	
    }
    @Test(priority = 2)
	public void verifyhomepage()
	
	{
		
		String title = driver.getTitle();
		Assert.assertEquals(title,"Automation Exercise");
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("https://automationexercise.com/"));
		WebElement logo = driver.findElement(By.xpath("//img[@src=\"/static/images/home/logo.png\"]"));
		Assert.assertTrue(logo.isDisplayed());
		
	}
    @Test(priority = 3)
	public void clickContactus() {
		WebElement contactusButton = driver.findElement(By.xpath("//a[@href=\"/contact_us\"]"));
		Assert.assertTrue(contactusButton.isEnabled());
		contactusButton.click();
	}
    @Test
	public void getintouchVisible()
	{
		WebElement getintouch = driver.findElement(By.partialLinkText("Get in Touch"));
		Assert.assertTrue(getintouch.isDisplayed());
		
	}
	

}
