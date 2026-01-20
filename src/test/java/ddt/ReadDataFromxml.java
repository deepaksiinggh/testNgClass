package ddt;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;




public class ReadDataFromxml {
 public	static WebDriver driver = null;
	@Parameters("url")
	@Test
	public void demoWebShop(String url) throws InterruptedException {
	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		Thread.sleep(3000);
		driver.close();
	}
	
	
	
	@Parameters({"url","browser","username","password"})
	@Test
	 public static void logIn( String url,String browser,String username,String password)  throws InterruptedException, IOException {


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

        driver.get(url);

      Thread.sleep(2000);
      driver.findElement(By.className("ico-login")).click();
      Thread.sleep(1000);
      driver.findElement(By.id("Email")).sendKeys(username);
      Thread.sleep(1000);
      driver.findElement(By.id("Password")).sendKeys(password);
      Thread.sleep(1000);
      driver.findElement(By.xpath("//input[@type='checkbox']")).click();
      Thread.sleep(1000);
      driver.findElement(By.xpath("//input[@value='Log in']")).click();
  }
}
