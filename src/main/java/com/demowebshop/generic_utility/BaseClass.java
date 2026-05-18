package com.demowebshop.generic_utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
public class BaseClass {
	@BeforeSuite
	public void configBeforeSuite() {
		System.out.println("Initiating Suite execution and connecting to DataBase");
		
	}
	@BeforeTest
public void configBeforeTest() {
		System.out.println("Initiating Test execution and Setting Environment Variables");
		
	}
	@BeforeClass
public void configBeforeClass() {
		System.out.println("Initiating Before Class execution");
		
		
	}
	@BeforeMethod
public void configBeforeMethod() {
		System.out.println("Initiating Before Method execution");
		WebDriver driver=null;
		if(Browser.contains(""))
		
	}
	@AfterMethod
public void configAfterMethod() {
		
	}
	@AfterClass
public void configAfterClass() {
		
	}
	@AfterTest
public void configAfterTest() {
		
	}
	@AfterSuite
public void configAfterSuite() {
		
	}

}
