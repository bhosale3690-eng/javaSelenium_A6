package org.automation.TestNGAunnotations;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class UndestandingConfigrationAnntation 
{
  @Test(priority = 2)
  public void testcases1()
  {
	  Reporter.log("this is @test method ", true);
  }
  @BeforeMethod
  public void beforemethod() 
  {
	  Reporter.log("this is @beforemethod", true);
  }
  @BeforeClass
  public void BeforeClass ()
  {
	  Reporter.log("this is @beforeclass method", true);
  }
  @BeforeTest
  public void BeforeTest()
  {
	  Reporter.log("this is @beforetest method", true);
  }
  @BeforeSuite
  public void BeforeSuite()
  {
	  Reporter.log("this is @BeforeSuite method", true);
  }
  
  @AfterMethod
  public void AfterMethod()
  {
	  Reporter.log("this is @AfterMethod method", true);
  }
  @AfterClass
  public void AfterClass() 
  {
	  Reporter.log("this is @AfterClass method", true);
  }
  @AfterTest
  public void AfterTest() 
  {
	  Reporter.log("this is @AfterTest method", true);
  }
  @AfterSuite
  public void AfterSuite() 
  {
	  Reporter.log("this is @AfterSuite method", true);
  }
  @AfterSuite
  public void AfterSuite1() 
  {
	  Reporter.log("this is @AfterSuite1 method", true);
  }
  @Test(priority = 1)
  public void beforesuite() 
  {
	  Reporter.log("this is @test method 2",true);
  }
  @BeforeTest
  public void BeforeTest2() 
  {
	  Reporter.log("this is beforetest2 methid",true);
  }
}
