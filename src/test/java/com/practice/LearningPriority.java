package com.practice;

import org.testng.annotations.Test;

public class LearningPriority {
	@Test(priority = 1)
	public void addNewMember() {
		System.out.println("New Member added");
	}
	
	@Test(priority = 2)
	public void editAddedMember() {
		System.out.println("the details of added member is changed");
	}
	
	@Test(priority = 3)
	public void deleteAddedMember() {
		System.out.println("the added member has been succesfullu deleted");
	}

}
