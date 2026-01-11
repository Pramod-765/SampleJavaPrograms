package com.ValidatingAnApplication;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidatingExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe");
		ChromeDriver	 driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();


		//EqualsIngnoreMethod

		String ExpectedTiltle =("Facebook");
		System.out.println(ExpectedTiltle);
	String ActualResult	=driver.getTitle();
	System.out.println(ActualResult);

	if(ExpectedTiltle.equals(ActualResult))
	{
		System.out.println("Both are same");
	}
	else 
	{
		
		System.out.println("Both are not Same");
	}
	
	if(ExpectedTiltle.equalsIgnoreCase(ActualResult))
	{
		System.out.println("Both are not same");
	}
	else {
		
		System.out.println("Both are  same");
	}
	
	
	if(ExpectedTiltle.contains(ActualResult))
	{
		System.out.println("Both are not same");
	}
	else {
		
		System.out.println("Both are  same");
	}
	}

}
