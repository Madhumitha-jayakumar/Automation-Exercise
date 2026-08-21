package com.autoshop.base;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import com.autoshop.pages.*;
public class BaseClass {
public WebDriver driver;
@BeforeClass

public void setup() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://automationexercise.com/");
	
}

@AfterClass

public void close()
{
	driver.quit();
}


}
