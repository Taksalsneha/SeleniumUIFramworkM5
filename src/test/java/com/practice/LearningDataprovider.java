package com.practice;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LearningDataprovider {
	@Test(dataProvider="DemoData")
	public void readDatafromDataProvider(String name, int age) {
		Reporter.log("My name is "+name+" and age is:"+age,true);
	}
	
	@DataProvider(name= "DemoData")
	public Object[][] getData() {
		
		Object[][] data=new Object[][] {
			{"Reshab",27},{"Chetan",24},{"Sneha",26}
		};
		return data;
	}
	
	@Test(dataProvider="resgisterData")
	public void printdata(String fn,String ln,String email1,String email2,String pass) {
		
		
	}

}
