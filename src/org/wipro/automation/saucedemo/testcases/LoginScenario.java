package org.wipro.automation.saucedemo.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.basePkg.InitiateBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;

public class LoginScenario extends InitiateBrowser
{
	//WD
	
	@Test
	public void tc01_login_func_valid_Credntial() throws Exception
	{
		
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username("standard_user");
		login.enter_password("secret_sauce");
		login.click_loginbttn();
		
		
		//"this.driver" is null
		
	}
	
}
