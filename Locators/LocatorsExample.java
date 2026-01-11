package com.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExample {

	

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\91765\\Desktop\\automation\\CoreJava\\BrowserDriverfiles\\chromedriver.exe" );
       ChromeDriver driver=new ChromeDriver();
       driver.get("https://www.facebook.com/");
       driver.manage().window().maximize();
       //driver.findElement(By.id("email")).sendKeys("Livetech");
       //Method 2
     //WebElement userName = driver.findElement(By.id("email"));
     
     //userName.sendKeys("livetech");
     //method 3
       
    // String userNameProperty ="Testing";
     //By userName=By.id("email");
    // WebElement user = driver.findElement(userName);
    // user.sendKeys(userNameProperty);
       //Name
       //driver.findElement(By.name("email")).sendKeys("livetech");
    //WebElement user = driver.findElement(By.name("email"));
   // user.sendKeys("Livetech");
   // WebElement pwd =driver.findElement(By.name("pass"));
   // pwd.sendKeys("rrrr");
    //Thread.sleep(5000);
       //Link
     // WebElement forgot = driver.findElementByLinkText("Forgotten password?");
      //forgot.click();
    // WebWlwmrnt forgot = driver.finElement(By.linkText("create page")
       
       //PARTIALL LINK TEXT
    // WebElement forg =  driver.findElementByPartialLinkText("Forgotten");
    // forg.click();
       
       //X path absolute
    //WebElement user = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input"));
    		 
       //user.sendKeys("livetech");
       //Relative Xpath
       
   // WebElement.userdef = driver.findElement(By.xpath("//*[@id=\"email\"]"));
    
    //userdef.sendKeys("Live");
    
  // WebElement userName= driver.findElement(By.xpath("//*[@id=\"pass\"]"));
   
   //userName.sendKeys("2345");
       
       // CSs selector
       
  //WebElement  userName =  driver.findElementByCssSelector("#email");
  //userName.sendKeys("LiveTech");
  //Thread.sleep(5000);
       
  //WebElement.btn  =   driver.findElement(By.cssSelector("button[name='login']"));
  //btn.click();
  //WebElement.userName = driver.findElement(By.cssSelector("button[name='value']"));
  //userName.click();
   //    WebElement btn = driver.findElement(By.cssSelector("button[name='login']"));
   //btn.click();
       
       
	}
	

}
