package com.qa.test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Day1 {

	@Test(groups= {"Smoke"})
	public void demo() {
		System.out.println("Hello");
	}
	
	@Test(enabled = false)               //It will safely skip this test case If already bug presented on this
	public void secondTest() {
		System.out.println("Good");
	}
	
	@BeforeSuite
	public void beforeSuiteTest() {
		System.out.println("I am the 1st one");
	}
	
	@AfterSuite
	public void afterSuiteTest() {
		System.out.println("I am the last one");
		System.out.println("I am doing my chnages");
	}

}
