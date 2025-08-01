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
import java.util.ArrayList;
import java.util.List;

public class newfile {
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

        WebElement travelCardClose= driver.findElement(By.xpath("//span[@data-cy='travel-card-close']"));
        travelCardClose.click();

        driver.findElement(By.xpath("(//span[text()='Hotels'])[1]")).click();
        Thread.sleep(5000);

        WebElement hotelvalid= driver.findElement(By.xpath("//div[@class='hsw-seo-header makeFlex perfectCenter']"));
        String hv=hotelvalid.getText();
        System.out.println(hv);

        WebElement selcab = driver.findElement(By.xpath("//span[@class='chNavIcon appendBottom2 chSprite chCabs inactive']"));
        selcab.click();
        Thread.sleep(7000);

        WebElement from = driver.findElement(By.xpath("//input[@data-cy='fromCity']"));
        from.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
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


        Actions a1 = new Actions(driver);


        WebElement ee = driver.findElement(By.xpath("(//span[@class='downArrow cswInputLabel'])[3]"));
        a1.click(ee).perform();


        WebElement hourElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[contains(text(),'06  Hr')]")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hourElement);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hourElement);

// Wait for "30 min"
        WebElement minuteElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[contains(text(),'30  min')]")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", minuteElement);

// Wait for "AM"
        WebElement amElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='AM']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", amElement);

        WebElement Element = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='APPLY']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", Element);

        driver.findElement(By.xpath("//a[text()='Search']")).click();

        Thread.sleep(5000);

        //img[@alt='Close']
        try {
            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Close']")));
            closePopup.click();
        } catch (Exception e) {
            System.out.println("Popup not found or already closed.");
        }


        // Select SUV Checkbox
        WebElement SUVSelect = driver.findElement(By.xpath("//span[text()='SUV']"));
        SUVSelect.click();

// Store all displayed charges in a list
        List<WebElement> priceElements = driver.findElements(By.xpath("//span[@class='cabDetailsCard_price__SHN6W']"));

// Initialize lowest charge
        double lowestCharge = Double.MAX_VALUE;
        Thread.sleep(1000);
// Loop through each price element and find the minimum
        for (WebElement priceElement : priceElements) {
            String priceText = priceElement.getText().replace("₹", "").replace(",", "").trim();
            try {
                double price = Double.parseDouble(priceText);
                if (price < lowestCharge) {
                    lowestCharge = price;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format: " + priceText);
            }
        }

// Display the lowest charge
        System.out.println("Lowest cab charge: ₹" + lowestCharge);
        WebElement moreEle = driver.findElement(By.xpath("//span[text()='More' and @class='darkGreyText']"));

        moreEle.click();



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

        // 🏨 Click on Hotels tab using JS to avoid interception
        WebElement hotelsTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Hotels']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hotelsTab);
        Thread.sleep(3000);

        // 👥 Click on Guest Dropdown
        WebElement guestDropdown = driver.findElement(By.xpath("//input[@id='guest']"));
        guestDropdown.click();
        Thread.sleep(2000);

        // 🔢 Extract Adult Count
        WebElement adultCount = driver.findElement(By.xpath("//span[@data-testid='adult_count']"));
        String adultNumber = adultCount.getText().trim();

        // 📋 Store in List
        List<Integer> adults = new ArrayList<>();
        adults.add(Integer.parseInt(adultNumber));

        // 🖨️ Display the result
        System.out.println("Adult count list: " + adults);


}




    @AfterMethod
    public void last() throws InterruptedException {

        Thread.sleep(7000);
        driver.close();

    }
}

////*[@id="top-banner"]/div[2]/div/div/div[2]/div[1]/div[1]/div[1]/div/div/div/input
//input[@type='text' and @id='fromCity']