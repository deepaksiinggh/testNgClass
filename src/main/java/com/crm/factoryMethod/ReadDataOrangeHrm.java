package com.crm.factoryMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataOrangeHrm {

	
	public static String readDataFromHRM(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(".//src//test//resources//orangeHrmConfig.properties");
		prop.load(fis);
		String data=prop.getProperty(key);
		return data;
		
	}
}
