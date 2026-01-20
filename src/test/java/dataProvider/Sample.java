package dataProvider;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.factoryMethod.ReadDataFromExcel;

public class Sample {
	
	

	 @Test(dataProvider = "orangehrmLogin",dataProviderClass = ReadDataFromExcel.class)

	public void orangeHrmLogin(String userName,String password) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        
	        driver.findElement(By.name("username")).sendKeys(userName);
	        Thread.sleep(1000);
	        driver.findElement(By.name("password")).sendKeys(password);
	        Thread.sleep(3000);
		
	}
	
}
