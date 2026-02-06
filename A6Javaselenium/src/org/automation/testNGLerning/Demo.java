package org.automation.testNGLerning;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo
{
   @Test
   public void test() 
   {
	   
   }
   @Test
   public void test1() 
   {
	 Reporter.log("test  1 ", true);
   }
   @Test
   public void test2() {
	   Reporter.log("test 2", true);
   }
}
