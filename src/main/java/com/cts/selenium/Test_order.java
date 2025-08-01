package com.cts.selenium;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Test_order {

    @BeforeMethod
    public void m(){
        System.out.println("open browser");
        System.out.println("maximize");
        System.out.println("implicitly Wait");

    }

    @Test
    public void test1(){
        System.out.println("actual test 1");
    }

    @Test
    public void test2(){
        System.out.println("Actual test 2");
    }

    @AfterMethod
    public void closure(){
        System.out.println("Close Browser");
    }
}
