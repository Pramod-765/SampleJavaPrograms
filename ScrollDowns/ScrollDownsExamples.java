package com.ScrollDowns;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownsExamples {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
	       driver.get("https://the-internet.herokuapp.com/2");
	       driver.manage().window().maximize();
	       JavascriptExecutor js = (JavascriptExecutor) driver;
	       
	       
	       
	}

}
