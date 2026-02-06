package org.automation.DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchingDataFromProerties
{
  public static void main(String[] args) throws IOException
  {
	  // 
	File file = new File("C:\\Users\\HP\\eclipse-workspace\\A6Javaselenium\\TestData1\\DWS.Properties");
	FileInputStream fis = new FileInputStream(file);
	Properties prop = new Properties();
	prop.load(fis);
	System.out.println(prop.getProperty("email"));
	System.out.println(prop.getProperty("URL"));
	System.out.println(prop.getProperty("password"));
	System.out.println(prop.getProperty("browser"));

}
}
