package com.saucedemo.pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    // '//' means 'search anywhere in the document'
    private By productsHeader = By.xpath("//span[text()='Products']");

    public boolean isProductsHeaderDisplayed(){
        return find(productsHeader).isDisplayed();
    }
}
