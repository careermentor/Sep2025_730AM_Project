package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class FBLoginSignupPage
{

	WebDriver driver;
	
	@BeforeMethod
	public void launchBrowser()
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		
	}
	
	@AfterMethod
	public void closeBrowser() throws Exception
	{
		Thread.sleep(5000);
		
		driver.close();
		
		
	}
	
	
	@Test(enabled=false)
	public void validate_login_funct_valid_credential() throws Exception
	{
		
		
		
		driver.findElement(By.id("email")).sendKeys("standard_user");
		
		driver.findElement(By.name("pass")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
	
		
	}
	
	@Test
	public void validate_sign_funct_valid_credential() throws Exception
	{
		
		driver.findElement(By.xpath("//*[text()='Create new account']")).click();
		
		driver.findElement(By.name("firstname")).sendKeys("John");
		
		Select dob_day = new Select(driver.findElement(By.name("birthday_day")));
		
		dob_day.selectByIndex(5);  //6
		//dob_day.selectByValue("8");  //8
		//dob_day.selectByVisibleText("9");  //9
		//dob_day.selectByContainsVisibleText("9"); //9
		
		Select dob_month = new Select(driver.findElement(By.name("birthday_month")));
		dob_month.selectByVisibleText("Jul");
		
		
		
		driver.findElement(By.xpath("//label[text()='Male']")).click();
		
		//driver.findElement(By.name("websubmit")).click();
		
		
	
	}
}
