package com.cts.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Hackpro {
    WebDriver driver= null;


    @BeforeMethod
    public void init() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();
        Thread.sleep(7000);
    }
    @Test
    public void testcase1() throws InterruptedException {

        WebElement popclose = driver.findElement(By.className("commonModal__close"));
        popclose.click();
        Thread.sleep(5000);

        WebElement selcab = driver.findElement(By.xpath("//span[@class='chNavIcon appendBottom2 chSprite chCabs inactive']"));
        selcab.click();
        Thread.sleep(7000);

        WebElement from = driver.findElement(By.xpath("//input[@data-cy='fromCity']"));
        from.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement searchDelhi = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Delhi']")
        ));
        searchDelhi.click();
        Thread.sleep(5000);

        //input[@type='text' and @title='To']

        WebElement searchManali = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='text' and @title='To']")
        ));
        searchManali.sendKeys("Manali");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[text()='Manali, Himachal Pradesh, India']")).click();

        //span[text()='Departure']
        driver.findElement(By.xpath("//span[text()='Departure']")).click();


// Navigate to December 2025
        while (true) {
            WebElement monthYearLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("DayPicker-Caption") // Adjust if needed
            ));
            String labelText = monthYearLabel.getText(); // e.g., "December 2025"

            if (labelText.contains("December") && labelText.contains("2025")) {
                break;
            }

            WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(@class,'DayPicker-NavButton--next')]")
            ));
            nextButton.click();
        }

// Select the date
        WebElement targetDate = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@aria-label='Tue Dec 23 2025']") // Adjust if needed
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", targetDate);


        driver.findElement(By.xpath("//span[text()='Pickup-Time']")).click();


        WebElement hourElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='06 Hr']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hourElement);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hourElement);

// Wait for "30 min"
        WebElement minuteElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='30 min']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", minuteElement);

// Wait for "AM"
        WebElement amElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='AM']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", amElement);

        //Select SUV Checkbox
        WebElement SUVSelect = driver.findElement(By.xpath("//span[text()='SUV']"));
        SUVSelect.click();

        WebElement more= driver.findElement(By.xpath("//span[text()='More' and @class='darkGreyText']"));
        more.click();

        WebElement giftcard = driver.findElement(By.xpath("//a[@data-cy='submenu_Giftcards']"));
        giftcard.click();

        Thread.sleep(5000);
        Actions a = new Actions(driver);
        a.scrollByAmount(0,300).perform();

        WebElement wedgiftcard = driver.findElement(By.xpath("//h3[text()='Wedding Gift Card']"));
        wedgiftcard.click();

        Thread.sleep(5000);
        Actions b = new Actions(driver);
        b.scrollByAmount(0,1000).perform();

        WebElement sendname= driver.findElement(By.xpath("//input[@name='senderName']"));
        sendname.click();
        sendname.sendKeys("lorry");

        WebElement sendmobno= driver.findElement(By.xpath("//input[@name='senderMobileNo']"));
        sendmobno.click();
        sendmobno.sendKeys("1234567890");

        WebElement sendemail = driver.findElement(By.xpath("//input[@name='senderEmailId']"));
        sendemail.click();
        sendemail.sendKeys("abc@cbc");

        WebElement buynow = driver.findElement(By.xpath("//button[text()='BUY NOW']"));
        buynow.click();

        Thread.sleep(5000);

        WebElement display1= driver.findElement(By.xpath("//p[text()='Please fill in the required information below.']"));
        String errormsg1= display1.getText();
        System.out.println(errormsg1);

        WebElement display2= driver.findElement(By.xpath("//p[text()='Please enter a valid Email id.']"));
        String errormsg2 =display2.getText();
        System.out.println(errormsg2);


        Thread.sleep(10000);

    }

    @AfterMethod
    public void last() throws InterruptedException {
        Thread.sleep(7000);
        driver.close();
    }
}

////*[@id="top-banner"]/div[2]/div/div/div[2]/div[1]/div[1]/div[1]/div/div/div/input
//input[@type='text' and @id='fromCity']