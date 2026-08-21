package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogoutPage {

    public WebDriver driver;

    // Constructor
    public LogoutPage(WebDriver driver) 
    {
        this.driver = driver;
    }

    // Click Logout button
    public void clickLogout() {
        WebElement logoutBtn = driver.findElement(
            By.xpath("//a[@href='/logout']"));
        logoutBtn.click();
    }

    // Verify user is on login page after logout
    public boolean isLoginPageDisplayed() 
    {
        WebElement loginText = driver.findElement(
            By.xpath("//h2[contains(text(),'Login to your account')]"));
        return loginText.isDisplayed();
    }
}