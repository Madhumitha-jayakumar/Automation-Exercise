package com.autoshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {

    public WebDriver driver;
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Navigate to Products Page
    public void navigateToProducts() {
        driver.get("https://automationexercise.com/products");
    }

    // Verify Products Page Title
    public String getProductsPageTitle() {
        return driver.getTitle();
    }

    // Verify ALL PRODUCTS text is visible
    public boolean isAllProductsVisible() {
        WebElement allProducts = driver.findElement(
            By.xpath("//h2[contains(text(),'All Products')]"));
        return allProducts.isDisplayed();
    }

    // Search for a product
    public void searchProduct(String productName) {
        WebElement searchInput = driver.findElement(
            By.id("search_product"));
        searchInput.clear();
        searchInput.sendKeys(productName);

        WebElement searchButton = driver.findElement(
            By.id("submit_search"));
        searchButton.click();
    }

    // Verify searched products visible
    public boolean isSearchedProductsVisible() {
        WebElement searchedText = driver.findElement(
            By.xpath("//h2[contains(text(),'Searched Products')]"));
        return searchedText.isDisplayed();
    }

    // Click View Product for first product
    public void clickViewFirstProduct() {
        WebElement viewProduct = driver.findElement(
            By.xpath("(//a[contains(@href,'product_details')])[1]"));
        viewProduct.click();
    }

    // Hover and Add first product to cart
    public void addFirstProductToCart() {
        WebElement addToCart = driver.findElement(
            By.xpath("(//a[contains(text(),'Add to cart')])[1]"));
        addToCart.click();
    }

    // Hover and Add second product to cart
    public void addSecondProductToCart() {
        WebElement addToCart = driver.findElement(
            By.xpath("(//a[contains(text(),'Add to cart')])[2]"));
        addToCart.click();
    }

    // Click Continue Shopping after adding to cart
    public void clickContinueShopping() {
        WebElement continueShopping = driver.findElement(
            By.xpath("//button[contains(text(),'Continue Shopping')]"));
        continueShopping.click();
    }

    // Click View Cart after adding to cart
    public void clickViewCart() {
        WebElement viewCart = driver.findElement(
            By.xpath("//a[contains(text(),'View Cart')]"));
        viewCart.click();
    }
}