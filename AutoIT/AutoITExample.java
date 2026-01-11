package com.AutoIT;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoITExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe");
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		WebElement userName = driver.findElement(By.id("txtUsername"));
		userName.sendKeys("JOSHI");
		
		WebElement passwrd = driver.findElement(By.id("txtPassword"));
		passwrd.sendKeys("Nandu@7899");
		
		driver.findElement(By.id("btnLogin")).click();
		
		
		
		
	}

}
