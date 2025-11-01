package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;


public class BrowserControl
{

	@Test
	public void validate_login_funct_valid_credential() throws Exception
	{
		
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		
		Thread.sleep(5000);

		driver.navigate().to("https://www.saucedemo.com/");
		
		Thread.sleep(5000);
		
		driver.navigate().back();
		
		Thread.sleep(5000);
		
		driver.navigate().forward();
		
		Thread.sleep(5000);
		
		driver.navigate().refresh();
		
		Thread.sleep(5000);
		
		
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		
		
		Thread.sleep(5000);
		
		//driver.close(); //one window at time which is current window
		driver.quit();  //all close window/tab
		
		
	}
	
}
