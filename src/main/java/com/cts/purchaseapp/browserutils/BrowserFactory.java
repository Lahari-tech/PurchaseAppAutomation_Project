package com.cts.purchaseapp.browserutils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BrowserFactory {
    private static WebDriver driver;

    //    public static WebDriver getBrowser(String browserName, String urlapp){
//        switch(browserName.intern().toLowerCase()){
//            case "chrome":
//                driver=new ChromeDriver();
//                break;
//            case "edge":
//                driver=new EdgeDriver();
//                break;
//            default:
//                ChromeOptions co=new ChromeOptions();
//                co.addArguments("--headless");
//                driver=new ChromeDriver(co);
//        }
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//        driver.get(urlapp);
//        return driver;
//
//    }
    public static WebDriver runLocal(String browserName) {
        switch (browserName.intern().toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;

    }

    public static WebDriver runRemote(String browserName, String ip) throws Exception {
        DesiredCapabilities ds = new DesiredCapabilities();
        ds.setBrowserName(browserName);
        switch (browserName.intern().toLowerCase()) {
            case "chrome":
                driver = new RemoteWebDriver(new URL(ip + "/wd/hub"), ds);
                break;
            case "edge":
                driver = new RemoteWebDriver(new URL(ip + "/wd/hub"), ds);
                break;
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        //driver.get(urlapp);
        return driver;

    }

    public static WebDriver getBrowser(String browserName, String wr, String hip) throws Exception {
        if (wr.intern().equalsIgnoreCase("cloud")) {
            driver = runRemote(browserName, hip);
        } else {
            driver = runLocal(browserName);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;
    }

    public static WebDriver getBrowser() throws NullPointerException {
        return driver;
    }

    public static void openurl(String url) {
        driver.get(url);
    }
}
