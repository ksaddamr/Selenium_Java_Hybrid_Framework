package com.automation.tests;

import org.testng.annotations.Test;

import com.automation.base.BaseClass;

public class AnnotationTest extends BaseClass {

	@Test(groups = "smoke")
	public void loginTest() {
	    System.out.println("Login Test === Only Somke Run");
	}
 
	@Test(groups = "regression")
	public void productTest() {
	    System.out.println("Product Test === Only regression Run");
	}

	@Test(groups = {"smoke", "regression"})
	public void cartTest() {
	    System.out.println("Cart Test === Both run");
	}
}