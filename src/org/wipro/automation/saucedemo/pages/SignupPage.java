package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.saucedemo.utiltiesPkg.ReadConfigElementData;

public class SignupPage 
{

	WebDriver driver;
	
	public SignupPage(WebDriver driver)
	{
		this.driver=driver;
	}

	public void click_createnewaccount_bttn() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigElementData.readelement("login_createnewaccount_xpath"))).click();
	}
	
	public void enter_firstname(String fname) throws Exception
	{
		driver.findElement(By.name(ReadConfigElementData.readelement("signup_firstname_name"))).sendKeys(fname);
	}
	
	public void enter_lastname(String lname) throws Exception
	{
		driver.findElement(By.name(ReadConfigElementData.readelement("signup_lastname_name"))).sendKeys(lname);
	}
	
	
	public void select_dob_day(String day) throws Exception
	{
		Select dob_day = new Select(driver.findElement(By.name(ReadConfigElementData.readelement("signup_day_name"))));
		dob_day.selectByVisibleText(day);
	}
	
	
	public void click_gen_male() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigElementData.readelement("signup_gender_male_xpath"))).click();
	}
	
}
