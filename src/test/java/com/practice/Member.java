package com.practice;

import org.testng.annotations.Test;

public class Member {
	@Test
	public void addNewMember() {
		System.out.println("New Member added");
	}
	
	@Test
	public void editAddedMember() {
		System.out.println("the details of added member is changed");
	}
	
	@Test
	public void deleteAddedMember() {
		System.out.println("the added member has been succesfullu deleted");
	}

}
