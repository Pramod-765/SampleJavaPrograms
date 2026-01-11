package com.TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotations {

	@Test
	
	public void test(){
		
		System.out.println("this my test case");
	}
	
@BeforeMethod
	
	public void beforeMethod(){
		
		System.out.println("test case will execute beforemethod ");
	}

@AfterMethod

public void afterMethod(){
	
	System.out.println("test case will execute aftermethod ");
}

@BeforeClass

public void beforeClase(){
	
	System.out.println("test case will execute beforeclase ");
}
@AfterClass

public void afterClase(){
	
	System.out.println("test case will execute afterclase ");
}
@BeforeSuite

public void beforesuite(){
	
	System.out.println("test case will execute beforesuite ");
}
@AfterSuite

public void aftersuite(){
	
	System.out.println("test case will execute aftersuite ");
}
@BeforeTest

public void beforetest(){
	
	System.out.println("test case will execute beforetest ");
}
@AfterTest

public void aftertest(){
	
	System.out.println("test case will execute aftertest ");
}

}
