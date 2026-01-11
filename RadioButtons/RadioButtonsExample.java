package com.RadioButtons;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonsExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe");
		ChromeDriver	 driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
WebElement tableProperty	=driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td"));

  List<WebElement>group1Elements  =  tableProperty.findElements(By.name("group1"));
  // System.out.println(group1Elements.size());
//int groupSize=group1Elements.size();
//System.out.println(groupSize);
  for(int i=0;i<group1Elements.size();i++)
  {
	  group1Elements.get(i).click();
	  Thread.sleep(5000);
	  
	  
	  for(int j=0;j<group1Elements.size();j++)
	  
	 
	  {
		  String element = group1Elements.get(j).getAttribute("value")+" "+group1Elements.get(i).getAttribute("Checked");
		  System.out.println(element);
		  
	  }
	  
  }

	}

}
