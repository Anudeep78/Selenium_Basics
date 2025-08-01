package com.cts.loginform;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.get("https://webapps.tekstac.com/selenium/LOGIN_WEBPAGE/index.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));


    }

    @Test
    public void tescase1(){

        WebElement email = driver.findElement(By.id("email"));
        WebElement pass = driver.findElement(By.id("pass"));
        WebElement login = driver.findElement(By.xpath("//input[@value='Login']"));


        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].value = 'abc@gmail.com';arguments[1].value = '1234'; arguments[2].click();", email, pass, login);

    }

}
