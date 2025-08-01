package com.cts.purchaseapp.pageobjects;

import org.openqa.selenium.WebDriver;

abstract public class BasePage {
    protected WebDriver driver;
    protected BasePage(WebDriver driver){
        this.driver=driver;
    }
    public String getPageTitle(){
        return driver.getTitle();
    }
}
