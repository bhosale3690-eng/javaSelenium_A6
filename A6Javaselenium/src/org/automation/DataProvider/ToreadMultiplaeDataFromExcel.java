package org.automation.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToreadMultiplaeDataFromExcel 
{
   public static void main(String[] args) throws EncryptedDocumentException, IOException
   {
	FileInputStream fis = new FileInputStream("./TestData1/DWS.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sheet = wb.getSheet("invalidcids");
	int rowcount = sheet.getPhysicalNumberOfRows();
	System.out.println(rowcount);
	 int cellcount = sheet.getRow(1).getPhysicalNumberOfCells();
	 System.out.println(cellcount);
	   
	String[][] data = new String [rowcount] [cellcount];
	for(int i =1; i<=rowcount; i++) 
	{
		for(int j=0; j<cellcount; j++) 
		{
			data[i-1] [j]=sheet.getRow(i).getCell(j).toString();
		}
	}
   for(String[] arr : data) 
   {
	  for(String data1:arr) 
	  {
		  System.out.println(data1 +" ");
	  }
	  System.out.println();
   }
   }
   }
   
