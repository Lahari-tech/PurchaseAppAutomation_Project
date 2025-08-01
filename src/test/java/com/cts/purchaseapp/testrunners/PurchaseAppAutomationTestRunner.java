package com.cts.purchaseapp.testrunners;

import com.cts.purchaseapp.browserutils.BrowserFactory;
import com.cts.purchaseapp.browserutils.CommonUtils;
import com.cts.purchaseapp.fwutils.CommonUtil;
import com.cts.purchaseapp.fwutils.PropertiesFileReader;
import com.cts.purchaseapp.fwutils.PurchaseAppDataProvider;
import com.cts.purchaseapp.pageobjects.HomePage;
import com.cts.purchaseapp.seleniumutils.ScreenShotUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PurchaseAppAutomationTestRunner {
    private WebDriver driver=null;
    private String bn=null;
    private String url=null;
    private String wr=null;
    private String remoteip=null;

    @BeforeMethod
    public void preSetup() throws Exception{

        try{
            bn= PropertiesFileReader.getPropertyValue("config","browsername");
            wr=PropertiesFileReader.getPropertyValue("config","wheretorun");
            remoteip=PropertiesFileReader.getPropertyValue("config","hubip");
            url=PropertiesFileReader.getPropertyValue("config","url");
            System.out.println(bn + " " + wr + " "+ remoteip + " " + url);
            driver= BrowserFactory.getBrowser(bn,wr,remoteip);
            BrowserFactory.openurl(url);

        }
        catch(Exception e){
            throw e;
        }
    }
    @Test(dataProvider="pudp",dataProviderClass= PurchaseAppDataProvider.class)
    public void verifyHomePageTitle(String expectedTitle) throws Throwable{
        try{
            HomePage hp=new HomePage(driver);
            String actualTitle=hp.getPageTitle();
            Assert.assertEquals(actualTitle,expectedTitle,"Title is not matching");
        }
        catch(Throwable E){
            ScreenShotUtil.takeScreenShot(driver);
            throw E;
        }

    }
    @Test(dataProvider = "pudp",dataProviderClass = PurchaseAppDataProvider.class)
    public void verifyThePriceValueInTextMessageWhenHideSelected(String item, String quantity){
        try{
            HomePage hp=new HomePage(driver);
            hp.enterQuantity(item,quantity);

        }
        catch(Throwable E){
            ScreenShotUtil.takeScreenShot(driver);
            throw E;
        }
    }
    @AfterMethod
    public void pastTest(){
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.close();
        driver.quit();
    }
}
