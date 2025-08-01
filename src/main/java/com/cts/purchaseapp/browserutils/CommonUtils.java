package com.cts.purchaseapp.browserutils;

public class CommonUtils {
    public static void sureWait(int seconds){
        try{
            Thread.sleep(seconds*1000L);
        }
        catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
}
