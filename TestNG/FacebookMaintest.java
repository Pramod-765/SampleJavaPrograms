package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class FacebookMaintest extends FacebookBasetest
{
@Test
public void FacebookLoginTest() {
	
	WebElement user = driver.findElement(By.name("email"));
	    user.sendKeys("Livetech");
	    WebElement pwd =driver.findElement(By.name("pass"));
	    pwd.sendKeys("rrrr");
	
	    
	    WebElement login  =   driver.findElement(By.cssSelector("button[name='login']"));
	    login.click();
	
	
}
}
