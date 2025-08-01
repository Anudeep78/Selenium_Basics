package com.cts.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class UsingFrame {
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

        driver.switchTo().frame("iframe_heading");

        WebElement frame = driver.findElement(By.xpath("//h2"));

        String n = frame.getText();
        System.out.println(n);
    }
}
