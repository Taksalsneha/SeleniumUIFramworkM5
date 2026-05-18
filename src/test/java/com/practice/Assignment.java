package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeSuite;

public class Assignment {

	static String Swagurl="https://www.saucedemo.com/";
	static String Orangeurl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	static String Swaguname="standard_user";
	static String Swagpass="secret_sauce";
	static String Orangeuname="Admin";
	static String Orangepass="admin123";
	WebDriver driver;
	public Assignment(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindAll({@FindBy(id="user-name"),@FindBy(name="username")})
	private WebElement userName;

	@FindAll({@FindBy(id="password"),@FindBy(name="password")})
	private WebElement userPassword;
	
	@FindAll({@FindBy(id="login-button"),@FindBy(css="[type='submit']")})
	private WebElement loginbtn;
	
	public WebElement getUserName() {
		return userName;
	}

	public WebElement getUserPassword() {
		return userPassword;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(Swagurl);
		Assignment assign=new Assignment(driver);
		assign.getUserName().sendKeys(Swaguname);
		assign.getUserPassword().sendKeys(Swagpass);
		assign.getLoginbtn().click();

	}
	

}
