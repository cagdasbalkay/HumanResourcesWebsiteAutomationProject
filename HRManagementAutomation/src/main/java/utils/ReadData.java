package utils;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ReadData {
	
	
	public static String readDataFromPropertiesFile(String filePath,String key ) throws IOException
	{
		FileReader fr = new FileReader(filePath);
		Properties prop = new Properties();
		
		
		prop.load(fr);
		
		return prop.getProperty(key);
		
		
		
	}

}
