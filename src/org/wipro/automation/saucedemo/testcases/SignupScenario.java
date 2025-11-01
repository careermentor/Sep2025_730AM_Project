package org.wipro.automation.saucedemo.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.basePkg.InitiateBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;
import org.wipro.automation.saucedemo.pages.SignupPage;

public class SignupScenario extends InitiateBrowser
{
	//WD
	
	@Test
	public void tc02_signup_func_valid_data() throws Exception
	{
		
		SignupPage signup = new SignupPage(driver);
		signup.click_createnewaccount_bttn();
		signup.enter_firstname("John");
		signup.select_dob_day("15");
		signup.click_gen_male();
		
	}
	
}
