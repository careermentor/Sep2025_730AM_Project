package org.wipro.automation.saucedemo.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.basePkg.InitiateBrowser;
import org.wipro.automation.saucedemo.datagenerator.TestDataGenerator;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;
import org.wipro.automation.saucedemo.pages.SignupPage;

public class SignupScenario_DDF extends InitiateBrowser
{
	//WD
	
	@Test(dataProvider="signup",dataProviderClass=TestDataGenerator.class)
	public void tc02_signup_func_valid_data(String firstname, String lastname, String dobday) throws Exception
	{
		
		SignupPage signup = new SignupPage(driver);
		signup.click_createnewaccount_bttn();
		signup.enter_firstname(firstname);
		signup.enter_lastname(lastname);
		signup.select_dob_day(dobday);
		signup.click_gen_male();
		
	}
	
}
