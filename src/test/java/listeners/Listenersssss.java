package listeners;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.baseClass.Base_Class;

@Listeners(com.crm.Listeners.Sample.class)
public class Listenersssss extends Base_Class {


	
	@Test()
	public void rcb() {
		System.out.println("hello deepak");
		fail();
	
	}
	


}
