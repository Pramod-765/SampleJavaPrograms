package com.VisibilityOfAnElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityOfAnWebElementExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe" );
	       ChromeDriver driver=new ChromeDriver();
	       driver.get("https://login.salesforce.com/");
	       driver.manage().window().maximize();
	       
	   WebElement userName  = driver.findElement(By.id("username"));
	   boolean diplayed=userName.isDisplayed();
	   System.out.println(diplayed);
	   userName.sendKeys("Livetech");
	   
	   WebElement pass  = driver.findElement(By.id("password"));
	   boolean displayed=pass.isDisplayed();
	   System.out.println(displayed);
	   pass.sendKeys("institue");
	   		
	      
	}

}
