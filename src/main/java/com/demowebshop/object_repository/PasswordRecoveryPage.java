package com.demowebshop.object_repository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PasswordRecoveryPage {
	
public WebDriver driver;
	
	public PasswordRecoveryPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[.='Forgot password?']")
	private WebElement forgotPasswordLink;
	
	@FindBy(id="Email")
	private WebElement emailField;
	
	@FindBy(name="send-email")
	private WebElement submitbtn;
	
	@FindBy(xpath="//div[@class='result']")
	private WebElement message;

	public WebElement getForgotPasswordLink() {
		return forgotPasswordLink;
	}

	public WebElement getEmailField() { 
		return emailField;
	}

	public WebElement getSubmitbtn() {
		return submitbtn;
	}

	public WebElement getMessage() {
		return message;
	}
	
	
	/*
	 * //public void sendPasswordRecovery(String validEmail){
	 * emailField.sendKeys(validEmail); submibtn.click();
	 */
	/*
	 * public String fetchRecoveryMsg() { return message.getText(); }
	 */
	
	public String getMessageText() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    return wait.until(ExpectedConditions.visibilityOf(message)).getText();
	}

	
}
