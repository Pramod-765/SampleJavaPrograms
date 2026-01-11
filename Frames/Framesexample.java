package com.Frames;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Framesexample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe" );
	       ChromeDriver driver=new ChromeDriver();
	       driver.get("https://jqueryui.com/droppable/");
	       driver.manage().window().maximize();
	       
	WebElement Frameproperty  =    driver.findElement(By.className("demo-frame"));
	driver.switchTo().frame(Frameproperty);
	WebElement drag =driver.findElement(By.id("draggable"));
	System.out.println(drag.getText());
	
	
	WebElement drop =driver.findElement(By.id("droppable"));
	System.out.println(drop.getText());
	
	Actions action=new Actions(driver);
	action.dragAndDrop(drag, drop).build().perform();
	driver.switchTo().defaultContent();
WebElement 	resizableproperty = driver.findElement(By.linkText("Resizable"));
	
resizableproperty.click();
	
	
	    
	}

}
