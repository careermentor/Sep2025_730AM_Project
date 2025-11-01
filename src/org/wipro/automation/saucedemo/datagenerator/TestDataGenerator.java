package org.wipro.automation.saucedemo.datagenerator;

import org.testng.annotations.DataProvider;

public class TestDataGenerator {

	@DataProvider(name="login")
	public Object[][] login_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1", "pass1"};  //1-D
		Object[][] data3 = {{"user1", "pass1"},{"user2", "pass2"},{"user3", "pass3"}};  //2-D
		return data3;
	}
	
	
	@DataProvider(name="signup")
	public Object[][] signup_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1", "pass1"};  //1-D
		Object[][] data3 = {{"John", "Lee","15"},{"David", "Seo","17"}};  //2-D
		return data3;
	}
	
}
