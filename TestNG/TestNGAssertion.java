package com.TestNG;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssertion {
	
	int expected = 6;
	int actual  =6;
	@Test
	public void assertiontest() {
		
		//Assert.assertEquals(expected, actual,"bothare not same");
		
		//Assert.assertNotEquals(expected, actual,"bothare not same");
		//Assert.assertTrue( actual>7,"False");
		//Assert.assertFalse( actual>7,"False");
		Assert.assertNull( actual,"object is null");


	}

}
