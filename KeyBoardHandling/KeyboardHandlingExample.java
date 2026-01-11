package com.KeyBoardHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardHandlingExample {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,300)", "");
		
		driver.findElement(By.id("userName")).sendKeys("livetecch");
		
	WebElement mail =	driver.findElement(By.id("userEmail"));
	mail.sendKeys("123@gmail.com");
	driver.findElement(By.id("currentAddress")).sendKeys("Hyderabad");
	 Actions action =new Actions(driver);
	 action.keyDown(Keys.CONTROL);
	 action.sendKeys("a");
	 
	 action.keyUp(Keys.CONTROL);	
	 
	 action .keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
	 
	 action .sendKeys(Keys.TAB).perform();
	 action.keyDown(Keys.CONTROL);
	 action.sendKeys("v");
	 
	 
	 action.perform();
	 

	}

}
