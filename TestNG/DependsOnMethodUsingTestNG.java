package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethodUsingTestNG {
	
	@Test
public void test1() {
	
	System.out.println("test1 is successfull");
	Assert.fail("LoginFail");
}
	@Test(dependsOnMethods="test1")
	public void test2() {
		
		System.out.println("test2 is successfull");
	}
	@Test(dependsOnMethods="test2")
	public void test3() {
		
		System.out.println("test3 is successfull");
	}


}
