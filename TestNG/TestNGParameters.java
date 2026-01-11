package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNGParameters {
@Test
@Parameters({"username","password"})
	
	public void logintest(String user,String password) {
		
		
		System.out.println("userName:"+user);
		System.out.println("password:"+password);
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		WebElement user1 = driver.findElement(By.name("email"));
	    user1.sendKeys(user);
	    WebElement pwd =driver.findElement(By.name("pass"));
	    pwd.sendKeys(password);
	
	    
	    WebElement login  =   driver.findElement(By.cssSelector("button[name='login']"));
	    login.click();
		
	}
}
