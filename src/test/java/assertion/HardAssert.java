package assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class HardAssert {

	
	@Test
	public void main() {
		String expected_Data = "Deepak";
		String actual_Data = "Deepaks";
//		assertEquals(expected_Data, actual_Data,"both data is not same");
//		System.out.println("both data is same");
//		assertNotEquals(expected_Data, actual_Data,"both data are same");
//		System.out.println("both data is not same");
		int a=10;
		int b=10;
//		assertTrue(a==b,"both datas are not same");
//		System.out.println(" both data is same");
		
		
//		assertFalse(a==b,"both datas are same");
//		System.out.println(" both data are not same");
		
		String str =null;
		String str1="Deepak";
		
//		assertNull(str,"str contains data");
//		System.out.println("str contains null");
		
		assertNotNull(str,"str not  contains data");
		System.out.println("str contains data");
		
	}
}
