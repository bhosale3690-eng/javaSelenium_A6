package org.automation.HomeWorkMethods;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import static org.automation.genericUtilities.FrameWorkConstants.*;

/**
 * The class file is maninly used to interact with the file and getch the test Data 
 * nedded for Autoamtion Application
 * 
 * @author Akshay
 * 
 */

public class Flib
/**
 * this method accpetsps the key and it will be fetch and value of the respective key 
 * in the given properties file 
 * @parmaeter key [string]
 * @return value [string]
 */
{
  public static String getpropertyValue(String key) 
  {
	  File file = new File(PROPERTIES_PATH);
	  FileInputStream fis = null;
	  try 
	  {
		  fis = new FileInputStream(file);
	  }
	  catch(FileNotFoundException e) 
	  {
		  e.printStackTrace();
	  }
	  Properties prop = new Properties();
	  try
	  {
		  prop.load(fis);
	  }
	  catch(IOException e)
	  {
		  e.printStackTrace();
	  }
	  String value = prop.getProperty(key);
	  return value;
	    
  }
  
  
  
  /*  this method is used to register the In WDS 
   * aplication and fetsch the data using the method .
   * @param sheetName
   * @param rowIndex
   * @param 
   * 
   * */
  public static String getWorkbookCellValue(String sheetName , int rowIndex , int cellIndex) 
  {
	  File file = new File(EXCEL_PATH);
	  FileInputStream fis = null;
	  Workbook wb = null;
	  try 
	  {
		  fis = new FileInputStream(file);
		  wb= WorkbookFactory.create(file);
	  }
	  catch(FileNotFoundException e) 
	  {
		  e.printStackTrace();
	  }
	  catch(IOException e) 
	  {
		  e.printStackTrace();
	  }
	  catch(EncryptedDocumentException e) 
	  {
		  e.printStackTrace();
	  }
	  String value = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).toString();
	  return value;
			 
	  

  }
  
  
  
}
