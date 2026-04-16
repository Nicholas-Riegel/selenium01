package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    // static: this field belongs to the class, not any instance. All page classes share one browser session.
    public static WebDriver driver;

    public void setDriver(WebDriver driver){
        
        // BasePage.driver (not this.driver) because static fields belong to the class, not an instance.
        BasePage.driver = driver;
    }

    // 'By' is an abstract class in Selenium. 
    // 'locator' will be something like 'By.name("Jones")'
    // 'By.name("Jones")'' returns an object (subclass) of the 'By' type
    protected WebElement find(By locator){

        return driver.findElement(locator);
    }

    protected void set(By locator, String text){
        find(locator).clear();
        find(locator).sendKeys(text);
    }

    protected void click(By locator){
        find(locator).click();
    }
}