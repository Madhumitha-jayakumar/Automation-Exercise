package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {
	public WebDriver driver;
	public RegistrationPage(WebDriver driver)
	{
		this.driver = driver;
	}
	public void selectTitle(String gender) {
		if (gender == "mr") {
			WebElement titlemr = driver.findElement(By.xpath("//input[@id=\"id_gender1\"]"));
			titlemr.click();
		}
		if(gender == "mrs") {
			WebElement titlemrs = driver.findElement(By.xpath("//input[@id=\"id_gender2\"]"));
			titlemrs.click();
		}
	}
	
	public void enterpassword(String password) {
		WebElement enterpassword = driver.findElement(By.id("password"));
		enterpassword.sendKeys(password);
		
	}
	public void selectDOB(String day, String month, String year) {
		WebElement dayDropdown = driver.findElement(By.id("days"));
		Select selectday = new Select(dayDropdown);
		selectday.selectByVisibleText(day);
		WebElement monthDropdown = driver.findElement(By.id("months"));
		Select selectmonth = new Select(monthDropdown);
		selectmonth.selectByVisibleText(month);
		WebElement yearDropdown = driver.findElement(By.id("years"));
		Select selectyear = new Select(yearDropdown);
		selectyear.selectByVisibleText(year);
		
	}
	public void enterFirstName(String firstName) {
        WebElement fname = driver.findElement(By.id("first_name"));
        fname.sendKeys(firstName);
    }

    // Enter Last Name
    public void enterLastName(String lastName) {
        WebElement lname = driver.findElement(By.id("last_name"));
        lname.sendKeys(lastName);
    }

    // Enter Company (optional)
    public void enterCompany(String company) {
        WebElement comp = driver.findElement(By.id("company"));
        comp.sendKeys(company);
    }

    // Enter Address
    public void enterAddress(String address) {
        WebElement addr = driver.findElement(By.id("address1"));
        addr.sendKeys(address);
    }

    // Select Country
    public void selectCountry(String country) {
        WebElement countryDropdown = driver.findElement(By.id("country"));
        Select selectCountry = new Select(countryDropdown);
        selectCountry.selectByVisibleText(country);
    }

    // Enter State
    public void enterState(String state) {
        WebElement st = driver.findElement(By.id("state"));
        st.sendKeys(state);
    }

    // Enter City
    public void enterCity(String city) {
        WebElement ct = driver.findElement(By.id("city"));
        ct.sendKeys(city);
    }

    // Enter Zipcode
    public void enterZipcode(String zipcode) {
        WebElement zip = driver.findElement(By.id("zipcode"));
        zip.sendKeys(zipcode);
    }

    // Enter Mobile Number
    public void enterMobile(String mobile) {
        WebElement mob = driver.findElement(By.id("mobile_number"));
        mob.sendKeys(mobile);
    }

    // Click Create Account Button
    public void clickCreateAccount() {
        WebElement createBtn = driver.findElement(By.xpath("//button[@data-qa=\"create-account\"]"));
        createBtn.click();
    }
}


