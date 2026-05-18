package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuildYourOwnComputerPage {

	public WebDriver driver;
	public BuildYourOwnComputerPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="product_attribute_16_3_6_19")
	private WebElement hdd400Radiobtn;
	
	@FindBy(id="add-to-cart-button-16")
	private WebElement addToCartbtn;
	
	public WebElement getHdd400Radiobtn() {
		return hdd400Radiobtn;
	}

	public WebElement getAddToCartbtn() {
		return addToCartbtn;
	}
	//Business Logic
	public void clickOn400On400GbRadiobtn() {
		hdd400Radiobtn.click();
	}
	
	public void clickOnAddtoCartbtn() {
		addToCartbtn.click();
	}
	
	public void chooseHddAndAddtocart()
	{
		hdd400Radiobtn.click();
		addToCartbtn.click();
	}
}
