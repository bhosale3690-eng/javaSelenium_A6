package org.capturingscreenshot;

import java.time.LocalDateTime;

public class AceesTimeAndateOfscreenshot 
{
  public static void main(String[] args) {
	LocalDateTime ldt = LocalDateTime.now();
	  String timestamp = ldt.toString().replace(":", "-");
	  System.out.println(timestamp);

}
}
