package com.qa.test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Day2 {
	
	@Test(groups= {"Smoke"})
	public void PersonalTest() {
		System.out.println("PersonalLoan");
	}

	@BeforeTest
	public void PersonTest() {
		System.out.println("I Will execute first");
	}
	
	@AfterTest
	public void PerTest() {
		System.out.println("Execute this last");
	}
	
	

}
