package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTestNG {

	
	
	@DataProvider(name="loginddata")
	
	public Object[][] getdata()
	{
		
	return new Object[][] 
			{
		{"Joshi","Laddu"},
		{"Joshi","Lang"},
		{"Jo","Ladu"},
		{"Joshi","L"},
			
	};
	}
	@Test(dataProvider="logindata")
	public void LoginTest(String username,String Password) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	WebElement username1 =	driver.findElement(By.id("email"));
	username1.sendKeys(username);
		
		
		 WebElement pwd =driver.findElement(By.name("pass"));
		   pwd.sendKeys(Password);
		   
		   WebElement login  =   driver.findElement(By.cssSelector("button[name='login']"));
		    login.click();
		
		
	}
	
}
