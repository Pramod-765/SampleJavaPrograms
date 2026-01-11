package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class OHRMMaintest extends OHRMbasetest
{
	@Test
	public void LoginTest() {
		
		WebElement userName = driver.findElement(By.id("txtUsername"));
		userName.sendKeys("JOSHI");
		
		WebElement password = driver.findElement(By.id("txtPassword"));
		password.sendKeys("Nandu@7899");
		
		driver.findElement(By.id("btnlogin")).click();
		
		WebElement welcomeProperty = driver.findElement(By.id("welcome"));
		
		driver.findElement(By.linkText("Logout")).click();
		
		
	}
}	
