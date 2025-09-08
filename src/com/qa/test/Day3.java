package com.qa.test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Day3 {
	
	@Test(timeOut = 4000)
	public void webLoginCarLoan() {
		System.out.println("webLoginCarLoan");	
	}
	
	@Test(groups= {"Smoke"})
	public void mobileLoginCarLoan() {
		System.out.println("mobileLoginCarLoan");	
	}
	
	@Test(dependsOnMethods = {"webLoginCarLoan","mobileLoginCarLoan"})
    public void loginAPILoginCarLoan() {
		System.out.println("LoginAPICarLoan");	
	}
	
	@BeforeMethod
	public void openTheBrowser() {
		System.out.println("Open the Browser");	
	}
	
	@AfterMethod
	public void closeTheBrowser() {
		System.out.println("Close the Browser");	
	}

}
