package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownsExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe" );
	       ChromeDriver driver=new ChromeDriver();
	       driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	       driver.manage().window().maximize();
	 WebElement  course =driver.findElement(By.id("course"));
	 
	 Select courseName =new Select(course);
	 
List<WebElement>	 courseNameOptions = courseName.getOptions();

System.out.println(courseNameOptions.size());

for(int i=0;i<courseNameOptions.size();i++)
{
System.out.println(courseNameOptions.get(i).getText());	

}
//System.out.println("Enhanced For loop");
//for(WebElement options : courseNameOptions)
//{
//System.out.println("The Text in dropdown list is :"+options.getText());	


//}
courseName.selectByIndex(1);
Thread.sleep(5000);
courseName.selectByVisibleText("Python");
Thread.sleep(5000);
courseName.selectByValue("js");
	 
	 
	       

	}

}
