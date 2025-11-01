package org.xyz.automation.saucedemo;

import java.time.Duration;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchElementState 
{

	@Test
	public void iconbasedcal() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		
		
		Thread.sleep(5000);
		
		boolean IscheckboxChecked = driver.findElement(By.id("remember")).isSelected();  //true
		Assert.assertEquals(IscheckboxChecked, true);
		
		System.out.println(IscheckboxChecked); //true
		
		boolean loginIsEnabled = driver.findElement(By.className("signin-btn")).isEnabled();  //true
		
		Assert.assertEquals(loginIsEnabled, true);
		
		driver.findElement(By.id("login1")).sendKeys("user1");
		driver.findElement(By.id("password")).sendKeys("pass12344");
		
		//Explicit waits
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.className("signin-btn"))));
		
		
		driver.findElement(By.className("signin-btn")).click();
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.name("state")), "Florida"));
		
		
		if(driver.findElement(By.id("div_login_error")).isDisplayed())
		{
			System.out.println(driver.findElement(By.id("div_login_error")).getText());
		}
		
		/*
		if(driver.findElement(By.className("signin-btn")).isEnabled())
		{
			driver.findElement(By.className("signin-btn")).click();
		}
		*/
		driver.close();
		
	}
	
}
