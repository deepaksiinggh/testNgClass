package ddt;

import java.io.IOException;

import org.testng.annotations.Test;

import com.crm.baseClass.Base_Class;

public class LaunchDemoWebShop extends Base_Class {

	   @Test
	    public void loginTest() throws IOException, InterruptedException {
	        preCondition();
	        logIn();
	        logOut();
	        postCondition();
	    }
}
