package pom;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import com.crm.pom.LogIn;


public class OrangeHrm {

	@Test
	public void hrmTestLogin() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		LogIn log = new LogIn(driver);
		log.userName().sendKeys("Admin");
		log.password().sendKeys("admin123");
		log.loginBtn().click();
		driver.close();
		
	}
}
