package com.TestNG;

import org.testng.annotations.Test;

public class TestNGEnabled {
	@Test(enabled=false)
public void DeleteEmployee() {
	System.out.println("deleteemployee");
}
	@Test(priority=2)
	public void EditEmployee() {
		System.out.println("editemployee");
	}
	@Test(enabled=false)
	public void AddEmployee() {
		System.out.println("Addmployee");
	}
	@Test(priority=1)
	public void UpdateEmployee() {
		System.out.println("Updateemployee");
	}
}
