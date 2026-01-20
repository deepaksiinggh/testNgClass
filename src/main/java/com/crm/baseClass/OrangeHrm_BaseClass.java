package com.crm.baseClass;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import com.crm.factoryMethod.ReadDataOrangeHrm;

public class OrangeHrm_BaseClass {


    public static WebDriver driver;
    public static WebDriverWait wait;
    
    
    

    @BeforeClass
    public static void preCondition() throws IOException {

    	String browser = ReadDataOrangeHrm.readDataFromHRM("browser");
    	String url = ReadDataOrangeHrm.readDataFromHRM("url");
      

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
    	String userName = ReadDataOrangeHrm.readDataFromHRM("username");
        String password = ReadDataOrangeHrm.readDataFromHRM("password");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys(userName);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1000);
       
    }

    
    
    @AfterMethod
    public static void logOut() throws InterruptedException {
    	WebElement userMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='oxd-userdropdown-tab']")));
        userMenu.click();

       Thread.sleep(3000);
        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout")));
        logoutBtn.click();
        
        Thread.sleep(3000);
    }

    
    
    
    @AfterClass
    public static void postCondition() {
        driver.quit();
    }
    
    
    
    
}
