package com.cts.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class C23_CheckingPrice {

    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.get("https://webapps.tekstac.com/PurchaseApp/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
    }
    @Test
    public void testcase1() {
        WebElement we = driver.findElement(By.xpath("//tr[2]/td[3]"));
        String n = we.getText();
        System.out.println(n);

        WebElement ws = driver.findElement(By.linkText("Computer"));
        ws.click();

        Set<String> allwindows = driver.getWindowHandles();
        System.out.println(allwindows.size());
        List<String> windowsList = new ArrayList<>(allwindows);
        System.out.println(driver.getTitle());
        driver.switchTo().window(windowsList.get(1));
        System.out.println(driver.getTitle());

        WebElement waa = driver.findElement(By.xpath("//h2"));
        String amount1 = waa.getText();
        String amount2 = amount1.split(" ")[1].replaceAll(",","");
        System.out.println(amount2);

        Assert.assertEquals(n,amount2);
        driver.close();
        driver.switchTo().window(windowsList.get(0));
        System.out.println(driver.getTitle());

    }
    @AfterMethod
    public void endit() throws InterruptedException {
        Thread.sleep(5000);
        driver.close();



    }
}
