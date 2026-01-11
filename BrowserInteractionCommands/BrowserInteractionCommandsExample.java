package com.BrowserInteractionCommands;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommandsExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe");
		ChromeDriver driver= new ChromeDriver();
		//get()
		driver.get("https://www.facebook.com/");
		//maximize()
		driver.manage().window().maximize();
		//get title
		//String title = driver.getTitle();
		System.out.println(driver.getTitle());

		// get current url

		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		//navigate to
		
		driver.navigate().to("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		driver.navigate().back();
		
		//Forward
		Thread.sleep(5000);
		driver.navigate().forward();
		
		//closed
		
		driver.close();
		driver.quit();

		

	}

}
