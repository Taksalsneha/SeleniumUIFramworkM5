package com.demowebshop.Login;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.HomePage;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.MyAccountPage;
import com.demowebshop.object_repository.PasswordRecoveryPage;

public class LoginUsingValidCredentialsTest {

	@Test
	public void loginValidUser() throws IOException {
		
		
		File file= new File("./src/test/resources/CommonDataLogin.properties");
		FileInputStream fis=new FileInputStream(file);
		Properties prop=new Properties();
		prop.load(fis);
		String browser=prop.getProperty("Browser");
		String url=prop.getProperty("URL");
		String email=prop.getProperty("ValidEmail");
		String pass=prop.getProperty("ValidPassword");
		String title=prop.getProperty("ExpectedTitle");
		fis.close();
		
		 //1.Launch Browser(Chrome)
		WebDriver driver=null;
		if(browser.contains("chrome")) {
			driver=new ChromeDriver();
		}
		HomePage hp=new HomePage(driver);
		LoginPage lp=new LoginPage(driver);
		MyAccountPage acp=new MyAccountPage(driver);
	     
	     driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// 2.Navigate to DemoWebShop
	     driver.get(url);
		// 3.Click on login link
	     hp.getLoginLink().click();
	     //driver.findElement(By.linkText("Log in")).click();
		 //4.Enter Valid email and password
	     lp.getEmailTextField().sendKeys(email);
	     lp.getPasswordTextField().sendKeys(pass);
			/*
			 * driver.findElement(By.id("Email")).sendKeys(email);
			 * driver.findElement(By.id("Password")).sendKeys(pass);
			 */
		 //5.Click on login button
	     lp.getLoginButton().click();
	     //driver.findElement(By.cssSelector("[value='Log in']")).click();
		 //6.Click on account link(email name link)
	     hp.getLoginLink().click();
	     //driver.findElement(By.xpath("//div[@class='header-links']/..//a[@class='account']")).click();
		// 7.Verify if user is navigated to "My Account" page
	     WebElement MyAcc = acp.getPageHeader();
	     if (MyAcc.isDisplayed()) {
	    	 System.out.println("The my account page is Displayed: Pass");
			}
	     else
	     {
	    	 System.out.println("The my account page is Displayed: Fail");
	     }
		// 8.Click on logout link
	     hp.getLogoutLink().click();
	     //driver.findElement(By.linkText("Log out")).click();
		 //9.Verify if user is navigated to home page.
	     //String expectedTitle="Demo Web Shop";
	     
	     String actualTitle=driver.getTitle();
	     if (actualTitle.equals(title)) {
	    	 System.out.println("The Testcase Status: Pass");
			
		} else {

			System.out.println("The Testcase Status: Fail");
		}

	}
	
	@Test
	public void checkForgotPasswordLink() throws IOException {
		
		File file= new File("./src/test/resources/CommonDataLogin.properties");
		FileInputStream fis=new FileInputStream(file);
		Properties prop=new Properties();
		prop.load(fis);
		String browser=prop.getProperty("Browser");
		String url=prop.getProperty("URL");
		
		//1.Launch Browser(Chrome)
		WebDriver driver=null;
		if(browser.contains("chrome")) {
			driver=new ChromeDriver();
		}
		HomePage hp=new HomePage(driver);
		PasswordRecoveryPage prp=new PasswordRecoveryPage(driver);  
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//2.Navigate to DemoWebShop
	     driver.get(url);
	  // 3.Click on login link
	     hp.getLoginLink().click();
	   //4.Click on forgotPasswordLink  
	     prp.getForgotPasswordLink().click();
	    //5.Enter Email address into Textfield
	     prp.getEmailField().sendKeys("Sneha@gmail.com");
	     //6.Click submitbutton
	     prp.getSubmitbtn().click();
	     
	     //7.Verify if Msg Should be Displayed
	     String actualMsg = prp.getMessageText();
	     
	     if(actualMsg.contains("Email with instructions has been sent to you.")) {
	    	    System.out.println("Test Case Status: Pass");
	    	} else {
	    	    System.out.println("Test Case Status: Fail");
	    	}
	     
			/*
			 * if(actualMsg.contains("Email with instructions has been sent to you.")) {
			 * System.out.println("Test Passed"); } else {
			 * System.out.println("Test Failed"); }
			 */
	     
		driver.close();
		
	}
}
