package com.TestNG;

import org.testng.annotations.Test;

public class TestNGGrouping {
	
	@Test(groups= "sanity")
	public void test1() {
		
		System.out.println("sanitesting case");
		
	}
	@Test(groups= "regression")
	public void test2() {
		
		System.out.println("regression testing case");
		
	}
	@Test(groups= "sanity,regression")
	public void test3() {
		
		System.out.println("sanitesting,regression case");
		
	}
}
