package com.TestNG;

import org.testng.annotations.Test;

public class TestNGPriority {
	@Test(priority=4)
public void DeleteEmployee() {
	System.out.println("deleteemployee");
}
	@Test(priority=1)
	public void EditEmployee() {
		System.out.println("editemployee");
	}
	@Test(priority=3)
	public void AddEmployee() {
		System.out.println("Addmployee");
	}
	@Test(priority=2)
	public void UpdateEmployee() {
		System.out.println("Updateemployee");
	}
}
