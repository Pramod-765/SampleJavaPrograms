package com.MultipleWindowsAndTabs;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowsAndTabsExample {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.gmail.com");
	       driver.manage().window().maximize();
	 String parent = driver.getWindowHandle();
	 System.out.println(parent);
	 
	WebElement help = driver.findElement(By.linkText("Help"));
	help.click();
	
	Set<String> child =driver.getWindowHandles();
	System.out.println(child);
	
	if(child.contains(parent))
	{
		
		System.out.println("true");
		
	}
	else
	{
		System.out.println("false");
	}
	

	}

}
