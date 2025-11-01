package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Calendars 
{

	@Test
	public void iconbasedcal() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		WebElement deptdate = driver.findElement(By.cssSelector("[data-cy='closeModal']"));
		deptdate.click();
		
		driver.findElement(By.cssSelector("[data-cy='departureDate']")).click();
		
		Thread.sleep(5000);
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		driver.findElement(By.cssSelector("[aria-label='Sat Nov 22 2025']")).click();
	
	}
	
	@Test(enabled=false)
	public void textbasedcal() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://practice-automation.com/calendars/");
		driver.manage().window().maximize();
		
		WebElement calfield = driver.findElement(By.xpath("//input[contains(@name,'selectorenteradate')]"));
		calfield.sendKeys("2008-05-16");
		
	//	Thread.sleep(5000);
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		
		driver.findElement(By.xpath("//button[text()='16']")).click();
		
		
	}
	
}
