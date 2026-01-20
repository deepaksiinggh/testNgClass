package com.crm.baseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.factoryMethod.ReadDataFromProperties;

public class Base_Class {

    public static WebDriver driver;
    public static WebDriverWait wait;

    @BeforeClass
    public static void preCondition() throws IOException {

    	String browser = ReadDataFromProperties.readDataProp("browser");
    	String url = ReadDataFromProperties.readDataProp("url");
      

        if (browser.equalsIgnoreCase("safari"))
            driver = new SafariDriver();
        else if (browser.equalsIgnoreCase("firefox"))
            driver = new FirefoxDriver();
        else if (browser.equalsIgnoreCase("edge"))
            driver = new EdgeDriver();
        else
            driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(url);
    }
    
    @BeforeMethod

    public static void logIn() throws InterruptedException, IOException {
    	  String userName = ReadDataFromProperties.readDataProp("username");
          String password = ReadDataFromProperties.readDataProp("password");
        Thread.sleep(2000);
        driver.findElement(By.className("ico-login")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("Email")).sendKeys(userName);
        Thread.sleep(1000);
        driver.findElement(By.id("Password")).sendKeys(password);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @AfterMethod
    public static void logOut() {
        driver.findElement(By.className("ico-logout")).click();
    }

    @AfterClass
    public static void postCondition() {
        driver.quit();
    }
}
