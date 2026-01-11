package com.EditboxORTestbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxExample {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe");
	
	ChromeDriver driver = new ChromeDriver();
    driver.get("https://www.facebook.com/");
	
    driver.manage().window().maximize();
  WebElement userName =  driver.findElement(By.id("email"));
    userName.sendKeys("Livetech");
    
    
    WebElement password =  driver.findElement(By.id("pass"));
    password.sendKeys("Institute");
    
    //getAttribute
  //String user = userName.getAttribute("value");
// System.out.println(user);
    
 //String obj = password.getAttribute("value");
 //System.out.println(obj);
 
    //getText
    
  WebElement forgot =driver.findElement(By.linkText("Forgotten password?"));
  
  String Forgotten =forgot.getText();
 System.out.println(Forgotten);
 
 
	}

}
