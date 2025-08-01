package com.cts.switchtoalert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Alert {
    WebDriver driver = null;


    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_alert");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
    }
    @Test
    public void alerts(){
        driver.switchTo().frame("iframeResult");
        driver.findElement(By.xpath("//body/button")).click();
    }
}
