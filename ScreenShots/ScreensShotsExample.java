package com.ScreenShots;



import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreensShotsExample {

	public static void main(String[] args) throws IOException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://facebook.com/");
		driver.manage().window().maximize();
		
		//File screenshot =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	
	//FileUtils.copyFile(screenshot,new File(".\\screenshots\\file.png"));
		
		WebElement facebook = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form"));
		File shot =	facebook.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(shot, new File (".\\screenshot\\fle.png"));
	
	
	
	}
	
}
