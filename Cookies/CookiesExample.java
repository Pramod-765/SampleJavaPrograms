package com.Cookies;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class CookiesExample {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
	       driver.manage().window().maximize();
	       driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
	       
	   Set<Cookie> cookie = driver.manage().getCookies();
	   
	   System.out.println(cookie.size());
	   
	   for(Cookie cookies:cookie) {
		   	
		  System.out.println(cookies.getName()+" "+cookies.getValue()); 
		   
	   }
	   
System.out.println(driver.manage().getCookieNamed("wd"));
	   
	   Cookie obj = new Cookie("My Cookie","adding");
	   driver.manage().addCookie(obj);
	   cookie= driver.manage().getCookies();
	   System.out.println(cookie.size());
	   
	   
	   driver.manage().deleteAllCookies();
	   cookie= driver.manage().getCookies();
	   
	   System.out.println(cookie.size());
	   
	   
	    		
	}

}
