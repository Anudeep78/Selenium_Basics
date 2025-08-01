package com.cts.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class MiniProject {
    WebDriver driver = null;
    WebDriverWait popUpWait = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12000));
        popUpWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Test
    public void testcase1() throws InterruptedException {

           //search
           WebElement search= driver.findElement(By.className("Pke_EE"));
           search.click();
           String searchT = "mobiles under";
           driver.findElement(By.className("Pke_EE")).sendKeys(searchT);
           List<WebElement> suggestion = popUpWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//form/ul/li")));
            for(WebElement searchh : suggestion){
            if(searchh.getText().toLowerCase().contentEquals("mobiles under 15000")){
                searchh.click();
                break;
            }
        }

           Thread.sleep(5000);


           WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            //verifyandvalidate
           WebElement text = driver.findElement(By.xpath("//span[@class='BUOuZu']/span"));
           String ver1 = text.getText();
           if(ver1.equalsIgnoreCase("mobiles under 15000")) {
               System.out.println("Verified");
           }
           else{
               System.out.println("Not Verified");
}
            //slider
           WebElement slider = driver.findElement(By.className("Oyj7AF"));
           WebElement right_handle = driver.findElement(By.xpath("//div[@class='iToJ4v D0puJn']"));
        System.out.println(right_handle.getLocation());



           Actions a =new Actions(driver);
           a.dragAndDropBy(right_handle,-180,0).perform();
           Thread.sleep(5000);


        Actions b =new Actions(driver);
        b.scrollByAmount(0,1500).perform();
        Thread.sleep(5000);

        //OS
        WebElement OS = driver.findElement(By.xpath("//section[16]//div[@class='FtQCb2 _3Owiq+'][1]"));
        OS.click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//div[text()='KaiOS']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//div[text()='Newest First']")).click();

        Thread.sleep(3000);

        //first five mobile prices
        List<WebElement> firstfivemobiles = driver.findElements(By.className("KzDlHZ"));
//      List<WebElement> mobileprice = driver.findElements(By.className("Nx9bqj._4b5DiR"));
        List<WebElement> mobileprice = driver.findElements(By.cssSelector(".Nx9bqj._4b5DiR"));

        for(int i=0;i<5;i++){
            System.out.println(firstfivemobiles.get(i).getText() + " - " + mobileprice.get(i).getText());

        }

        WebElement firstprice = driver.findElement(By.cssSelector(".Nx9bqj._4b5DiR"));
        String textt = firstprice.getText().replaceAll("[^0-9]", ""); // Remove non-numeric characters
        int priceValue = Integer.parseInt(textt);
        Assert.assertTrue(priceValue < 30000);
        System.out.println("First mobile is less than 30000");

        driver.close();

    }

    public static void handleRetryPopUp(WebDriver driver) {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            System.out.println("Checking for retry pop-up...");
            WebElement tryButton = shortWait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='retry_btn']"))
            );
            tryButton.click();
            System.out.println("Pop-up detected and closed successfully.");
        } catch (TimeoutException e) {
            System.out.println("No pop-up appeared within 3 seconds.");
        } catch (Exception e) {
            System.out.println("Error while handling pop-up: " + e.getMessage());
        }
    }


}
