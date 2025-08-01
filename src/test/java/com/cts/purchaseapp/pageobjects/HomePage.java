package com.cts.purchaseapp.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{
    @FindBy(xpath="//input[@id='ComputerQuantity']")
    WebElement computerQuantity;
    public HomePage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }
    public void enterQuantity(String item, String quantity){
        if(item.equalsIgnoreCase("Computer")){
            computerQuantity.sendKeys(quantity);
        }
        else{
            System.out.println("none");
        }
//        else if(){
//
//        }
    }


}
