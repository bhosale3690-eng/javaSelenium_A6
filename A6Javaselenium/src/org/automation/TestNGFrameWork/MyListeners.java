package org.automation.TestNGFrameWork;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class MyListeners extends BaseTest implements ITestListener
{

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("[testCase"+result.getName()+"has started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result)
	{
		Reporter.log("[testCase"+result.getName()+"has successfully ",true);
	}
	
      
	@Override
	public void onTestFailure(ITestResult result)
	{
		Reporter.log("TestCase"+result.getName()+"TestCase Has Feaild ");
		
		String ltd = LocalDateTime.now().toString();
		String datetime = ltd.replace(":", "-");
	    TakesScreenshot ts = (TakesScreenshot)driver;
	    File src = ts.getScreenshotAs(OutputType.FILE);
	    File dest = new File("./Errorshots/"+result.getName()+datetime+"screenshot.png");
	  try {
	  FileHandler.copy(src, dest);
	  }
	  catch(Exception e) 
	  {
		  // to do Auto ganerate cathch block
		  e.printStackTrace();
	  }
	}

	@Override
	public void onTestSkipped(ITestResult result)
	{
		Reporter.log("[testCase"+result.getName()+" test cases has Skipped  ",true); 
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result)
	{
		Reporter.log("[testCase"+result.getName()+" test cases has TestFailedButWithinSuccessPercentage  ",true);	
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result)
	{
		Reporter.log("[testCase"+result.getName()+" test cases has TestFailedWithTimeout ",true);		
	}

	@Override
	public void onStart(ITestContext context)
	{
		Reporter.log("<test>"+context.getName()+" test cases has Started ",true);			
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("<test>"+context.getName()+" test cases has Finished ",true);			
	}

}
