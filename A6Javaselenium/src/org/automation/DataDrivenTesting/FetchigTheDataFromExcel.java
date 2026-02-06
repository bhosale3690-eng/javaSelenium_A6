package org.automation.DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchigTheDataFromExcel
{
  public static void main(String[] args) throws EncryptedDocumentException, IOException
  {
	 File file = new File("./TestData1/DWS.xlsx");
	 FileInputStream fis = new FileInputStream(file);
	 Workbook wb= WorkbookFactory.create(fis);
	Sheet sheet = wb.getSheet("Register");
	
	//Targeter the row
    Row row = sheet.getRow(1);
    
    //Fetching the Data or Email or cell no 3 
	Cell cell = row.getCell(3);
	
	// Fetching the Last name Or Cell no 2
	 Cell cell2 = row.getCell(2);
	 
	 // Fetching the FistName or cell no 1
	 Cell cell1 = row.getCell(1);
	 //Fetching the Password or cell no 4
	  Cell cell3 = row.getCell(4);
	 System.out.println("------------DATA-------------");
	 System.out.println("Email :- "   +cell.toString());
	 System.out.println("LastName :- "+cell2.toString());
	 System.out.println("FistName :- "+cell1.toString());
	 System.out.println( "Password :-"+cell3.toString());
	 
	 
	  
}
}
