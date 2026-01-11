package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class OHRMbasetest {
	
	public static WebDriver driver;
	String applicationURL ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
@BeforeMethod()
	public void applicationLaunch() {
	
		driver = new ChromeDriver();
		driver.get(applicationURL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
				
	
}





@AfterMethod()
public void applicationClose() {
	
	//driver.close();
	
}
}
