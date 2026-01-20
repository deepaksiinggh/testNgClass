package helperMethod;
import static org.testng.Assert.fail;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DependsOnMethod {

	@Test(dependsOnMethods = "mi")
	public void rcb() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.royalchallengers.com/");
		driver.close();
	}

	@Test(priority = -2)
	public void mi() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.mumbaiindians.com/");
		driver.close();
		fail("grouping");
	}
	
		@Test(priority = 3)
		public void csk() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
		}
		
	
	
	
	// to achive this we are using depends on method
}
