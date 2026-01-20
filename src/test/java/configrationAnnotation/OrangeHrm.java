package configrationAnnotation;

import org.testng.annotations.Test;

import com.crm.baseClass.OrangeHrm_BaseClass;

public class OrangeHrm extends OrangeHrm_BaseClass {
	
	

	@Test
	public void testHrm() {
		
	   String expected_Url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	   String current_Url = driver.getCurrentUrl();
	   
	   if(expected_Url.equals(current_Url)) 
		   
		   System.out.println("You are in HRM Page");
	   else 
		   System.out.println("You are in wrong Page");
	   
	   
	}
}
