package testNGDemo;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario 
{
	
	@Test
	public void first_testcase()
	{
		System.out.println("first_testcase");
		//Assert.assertEquals("Hello", "Hello World"); //hard assertion
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("Hello", "Hello World");  //soft assert
		
		System.out.println("this test case got failed");
		
		sa.assertAll();
	}
	
	@Test(groups="Smoke")
	public void second_testcase()
	{
		System.out.println("second_testcase");
	}
	
	@Test(groups="Sanity")
	public void third_testcase()
	{
		System.out.println("third_testcase");
	}
	
	
	@Test(groups="Regression")
	public void forth_testcase()
	{
		System.out.println("forth_testcase");
	}
	
	@Test(groups={"Regression","Sanity"})
	public void fifth_testcase()
	{
		System.out.println("fifth_testcase");
	}
	
	@Test
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
	}
	
	
}
