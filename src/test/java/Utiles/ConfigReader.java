package Utiles;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	
	 Properties properties;
	
	 String path=".\\src\\test\\resources\\config.properties";
	 
	 public ConfigReader() throws Exception
	 {
		 properties= new Properties();
		 
		try( FileInputStream file = new FileInputStream(path))
		
		{ 
		 properties.load(file);
		}
		catch(Exception e)
		
		{
			e.printStackTrace();
			
			throw new Exception("File Loading failed.......");
		}
	 }
	 
	 public String getProperty(String key)
	 {
		 return properties.getProperty(key);
	 }

	 public int getIntProperty(String key)
	 
	 {
		 return Integer.parseInt(getProperty(key));
	 }
}
