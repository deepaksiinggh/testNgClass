package assertion;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Myntra {

	@Test
	public void main() throws InterruptedException {
		
		String expected_Url ="https://www.myntra.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Reporter.log("hello i am deepak",true);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		assertEquals(expected_Url, driver.getCurrentUrl()," i am not in targeted page");
		Reporter.log("i am in targeted page",true);
		Actions act = new Actions(driver);
		WebElement men = driver.findElement(By.xpath("//a[text()='Men']"));
		act.moveToElement(men).perform();
		Thread.sleep(2000);
		
		WebElement jacket = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		
		assertTrue(jacket.isDisplayed(),"jacket is not visible ");
		Reporter.log("jacket is visible",true);
	
		
	}
	
	
	
	@Test(enabled = false)
	
	public void softAssertss() throws InterruptedException {
		String expected_Url ="https://www.myntra.com/";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		
		assertEquals(expected_Url, driver.getCurrentUrl()," i am not in targeted page");
		System.out.println("i am in targeted page");
		SoftAssert asse = new SoftAssert();
		Actions act = new Actions(driver);
		WebElement men = driver.findElement(By.xpath("//a[text()='Men']"));
		act.moveToElement(men).perform();
		Thread.sleep(2000);
		
		WebElement jacket = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		
		asse.assertTrue(jacket.isDisplayed(),"jacket is not visible ");
		System.out.println("jacket is visible");
		
//		cntrl+shift+c
	}
	
	
	
}
