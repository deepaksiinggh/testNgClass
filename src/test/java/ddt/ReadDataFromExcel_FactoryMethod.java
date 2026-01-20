package ddt;

import java.io.IOException;
import java.util.Arrays;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.factoryMethod.ReadDataFromExcel;

public class ReadDataFromExcel_FactoryMethod {

	@Test
	public void main() throws EncryptedDocumentException, IOException {
		
		String data[][] = ReadDataFromExcel.readSingleData();
		System.out.println(Arrays.deepToString(data));
		Object [][] multiData = ReadDataFromExcel.readSingleData();
		System.out.println(multiData);
		
	}
}
