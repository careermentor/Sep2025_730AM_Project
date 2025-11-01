package org.wipro.automation.saucedemo.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.basePkg.InitiateBrowser;
import org.wipro.automation.saucedemo.datagenerator.TestDataGenerator;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;

public class LoginScenario_DDF extends InitiateBrowser
{
	//WD
	
	@Test(dataProvider="login",dataProviderClass=TestDataGenerator.class)
	public void tc01_login_func_valid_Credntial(String username, String password) throws Exception
	{
		
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username(username);
		login.enter_password(password);
		login.click_loginbttn();
		
		
	}
	
	
	
}
