package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class FetchDataRuntime_TCE
{

	WebDriver driver;
	
	@Test
	public void login_funct()
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		String expURL = "https://www.facebook.com/";
		
		driver.get(expURL);
		driver.manage().window().maximize();
		
		String actURL = driver.getCurrentUrl();
		
		Assert.assertEquals(actURL, expURL);
		
		String expLoginPageTitle = "Facebook – log in or sign up";
		
		String actLoginPageTitle = driver.getTitle();
				
		Assert.assertEquals(actLoginPageTitle, expLoginPageTitle);
		
		//String expUsernameTB = "Email address or phone number";
		
		String actUsernameTB = driver.findElement(By.id("email")).getAttribute("placeholder");
		
		Assert.assertEquals(actUsernameTB, "Email address or phone number");
		
		driver.findElement(By.id("email")).sendKeys("user1");
		
		//compare login button
		Assert.assertEquals(driver.findElement(By.name("login")).getText(), "Log in");
		
		System.out.println(driver.findElement(By.name("login")).getLocation());
		System.out.println(driver.getPageSource());
		
		
		
		
	}
}
