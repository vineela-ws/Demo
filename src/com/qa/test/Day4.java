package com.qa.test;

import org.testng.annotations.Test;

public class Day4 {

	@Test
	public void webLoginHomeLoan() {
		System.out.println("webLoginHomeLoan");	
	}
	
	@Test(groups= {"Smoke"})
	public void mobileLoginHomeLoan() {
		System.out.println("mobileLoginHomeLoan");	
	}
	
	@Test
    public void loginAPILoginHomeLoan() {
		System.out.println("LoginAPIHomeLoan");	
	}

}
