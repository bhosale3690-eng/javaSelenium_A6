package org.automation.PopupHandling;

import java.time.LocalDateTime;

public class UnderstandingDynamicXpath
{
  public static void main(String[] args)
{
	  // THIS IS LOGIC FOR CALENDER HANDLING POPUP
	 LocalDateTime ldt = LocalDateTime.now();
	 int date = ldt.getDayOfMonth();
	 String monthtemp = ldt.getMonth().toString();//DECEMBER
	 String month = monthtemp.charAt(0)+monthtemp.substring(1).toLowerCase();//DECEMBER
	 System.out.println("//div[text()'"+month+"']/../..//span[text()='"+date+"']");
}
}
