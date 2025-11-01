package org.xyz.automation.saucedemo;

import java.util.List;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;


public class SauceDemoLoginPage
{

	@Test
	public void validate_login_funct_valid_credential() throws Exception
	{
		
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.get("https://www.saucedemo.com/");

		
		
		driver.manage().window().maximize();
		
		
		WebElement username = driver.findElement(By.id("user-name"));
		username.sendKeys("standard_user");
		
		
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		
		
		Thread.sleep(5000);
		
		List<WebElement> listofprod  = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
		
		System.out.println(listofprod.get(0).getText());
		
		/*
		
		if(listofprod.size()>0)
		{
			//listofprod.get(1).click();
			
			for(WebElement link: listofprod)
			{
				System.out.println(link.getText());
			}
		}
		*/
		//listofprod.get(1).click();
		
		//System.out.println(listofprod.size());
		
		//driver.close();
	
		 
		
	}
	
}
