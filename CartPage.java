package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {

    public WebDriver driver;

    
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    
    public void navigateToCart() {
        driver.get("https://automationexercise.com/view_cart");
    }

    
    public boolean isCartPageDisplayed() {
        WebElement cartText = driver.findElement(
            By.xpath("//li[@class='active']//a[contains(text(),'Shopping Cart')]"));
        return cartText.isDisplayed();
    }

    // Verify products are in cart
    public boolean isProductInCart() {
        WebElement cartProducts = driver.findElement(
            By.xpath("//table[@id='cart_info_table']"));
        return cartProducts.isDisplayed();
    }

    // Remove first product from cart
    public void removeFirstProduct() {
        WebElement deleteButton = driver.findElement(
            By.xpath("(//a[@class='cart_quantity_delete'])[1]"));
        deleteButton.click();
    }

    // Verify cart is empty
    public boolean isCartEmpty() {
        WebElement emptyCart = driver.findElement(
            By.xpath("//b[contains(text(),'Cart is empty')]"));
        return emptyCart.isDisplayed();
    }

    // Get product name in cart
    public String getProductName() {
        WebElement productName = driver.findElement(
            By.xpath("(//td[@class='cart_description']//h4)[1]"));
        return productName.getText();
    }

    
    public String getProductPrice() {
        WebElement productPrice = driver.findElement(
            By.xpath("(//td[@class='cart_price']//p)[1]"));
        return productPrice.getText();
    }

    
    public String getProductQuantity() {
        WebElement productQty = driver.findElement(
            By.xpath("(//td[@class='cart_quantity']//button)[1]"));
        return productQty.getText();
    }

    
    public void clickProceedToCheckout() {
        WebElement checkoutBtn = driver.findElement(
            By.xpath("//a[contains(text(),'Proceed To Checkout')]"));
        checkoutBtn.click();
    }
}