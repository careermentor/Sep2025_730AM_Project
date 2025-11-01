package org.xyz.automation.saucedemo;


import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;


public class HandleKbMouse_windows
{

	WebDriver driver;
	
	@Test(enabled=true)
	public void handleFrames() throws Exception
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		driver.get("https://demoqa.com/frames");
		driver.manage().window().maximize();
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		driver.switchTo().frame("frame1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		CaptureScreens.testresults(driver,"handleFrames");
	}
	
	@Test(enabled=true)
	public void handleAlerts() throws Exception
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		
		driver.findElement(By.className("signin-btn")).click();
		
		//CaptureScreens.testresults(driver,"handleAlerts_1");
		
		driver.switchTo().alert().accept();
		
		CaptureScreens.testresults(driver,"handleAlerts_2");
		
	}

	@Test(enabled=false)
	public void handleTabsWindows() throws Exception
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		driver.get("https://santoshmodi.com/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("(//a[text()='Services'])[1]"))).keyUp(Keys.CONTROL).perform();
		
		Set<String> windowsid = driver.getWindowHandles();
		System.out.println(windowsid);
		
		Iterator<String> itr = windowsid.iterator();
		
		String win1 = itr.next();
		String win2 = itr.next();
		
		
		Thread.sleep(5000);
		
		driver.switchTo().window(win2);
		
		Thread.sleep(5000);
		
		driver.switchTo().window(win1);
		
		/*
		String data1 = "Java";
		System.out.println(data1);
		
		//Array
		Object[] data2 = {"Java", "Python"};
		System.out.println(data2[0]);
		System.out.println(data2[1]);
		
		
		
		//List + ListArray
		List<String> list = new ArrayList<>();
		
		list.add("Selenium");
		list.add("Cypress");
		list.add("Selenium");
		
		System.out.println(list);
		System.out.println(list.get(0));
		System.out.println(list.get(1));
		System.out.println(list.get(2));
		
		Set<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("Java"); // Duplicate ignored
		
        System.out.println(set);
        */
	}
	
	@Test(enabled=false)
	public void handleDragdrop() throws Exception
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		driver.get("https://demoqa.com/droppable");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		Thread.sleep(5000);
		
		WebElement src = driver.findElement(By.id("draggable"));
		
		WebElement tgt = driver.findElement(By.id("droppable"));
		
		act.dragAndDrop(src, tgt).perform();
		
	}
	
	@Test(enabled=false)
	public void handlemouse() throws Exception
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		driver.get("https://www.mphasis.com/home.html");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		//act.doubleClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		//act.contextClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();  //right click
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']"))).perform();
		
		//act.click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).perform();
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).keyUp(Keys.CONTROL).perform();
		
		
	
	}
	
	@Test(enabled=false)
	public void handlekeyboard() throws Exception
	{
		
		driver= new EdgeDriver();  //launch the edge browser
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		//act.sendKeys("user1").perform();
		
		Thread.sleep(5000);
		
		//act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		
		//act.sendKeys("user2").perform();
		
		//act.sendKeys(Keys.TAB).perform();
		
		//act.sendKeys("pass1234").perform();
		
		//act.sendKeys(Keys.ENTER).perform();
	
	
	}
}
