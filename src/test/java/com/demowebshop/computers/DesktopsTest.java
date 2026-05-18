package com.demowebshop.computers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.ShoppingCartPage;

public class DesktopsTest {

	@Test
	public void addProductToCart()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		//Click computers
		driver.findElement(By.partialLinkText("Computers")).click();
		driver.findElement(By.partialLinkText("Desktops")).click();
		
		Select sortBy=new Select(driver.findElement(By.id("products-orderby")));
		sortBy.selectByValue("https://demowebshop.tricentis.com/desktops?orderby=5");
		Select displayPerpage=new Select(driver.findElement(By.id("products-pagesize")));
		displayPerpage.selectByValue("https://demowebshop.tricentis.com/desktops?orderby=5&pagesize=4");
		driver.findElement(By.xpath("//div[@data-productid='16']//input")).click();
		driver.findElement(By.id("product_attribute_16_3_6_19")).click();
		driver.findElement(By.id("add-to-cart-button-16")).click();
		//click on shopping cart
		driver.findElement(By.linkText("Shopping cart")).click();
		//Verify
		ShoppingCartPage sp=new ShoppingCartPage(driver);
		String expectedProductname="Build your own computer";
		if(sp.fetchProductName().contains(expectedProductname)) {
			System.out.println("Testcase Result:Pass");
		}
		else
		{
			System.out.println("Testcase Result:Fail");
		}			
	}
	
}
