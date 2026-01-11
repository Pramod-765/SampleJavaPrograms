package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe" );
	       ChromeDriver driver=new ChromeDriver();
	       driver.get("https://omayo.blogspot.com/");
	       driver.manage().window().maximize();
	       
	 WebElement elert   =   driver.findElement(By.id("alert1"));
	 
	 elert.click();
	 Thread.sleep(3000);
	Alert alertmassage=driver.switchTo().alert();
//alertmassage.accept();
	//alertmassage.dismiss();	
	String text =alertmassage.getText();
	System.out.println(text);

	

	 

	}

}
	