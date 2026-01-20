package configrationAnnotation;
import static org.testng.Assert.fail;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test; 

import com.crm.baseClass.Base_Class;

public class demoWebShop extends Base_Class {

	@Test
	public void serachField() {
		String data = "computer";
		WebElement search =driver.findElement(By.id("small-searchterms"));
		search.sendKeys(data);
		
		if(data.equals(search.getAttribute("value"))) {
			System.out.println("sucessfully send values");
		}else {
			postCondition();
			fail();
		}
	}
	
	
}
