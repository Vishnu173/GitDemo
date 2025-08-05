package test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class testing4 {

	@Test(groups= {"Smoke"})
	public void Webloginhomeloan()
	
	{
		//Selenium
		System.out.println("homeloan login information from web");
	}
	
	
	@Test
	public void Mobileloginhomeloan()
	{
		//Appium
		System.out.println("homeloan login information from mobile");
	}
	
	@BeforeMethod
	public void bfeverymethod()
	{
		System.out.println("i will execute before each test case in testing4");
	}
	
	@AfterMethod
	public void afeverymethod()
	{
		System.out.println("i will execute after each test case in testing4");
	}
	
	@Parameters({"URL","APIKey/Username"})
	@Test
	public void LoginAPIhomeloan(String urlname, String key)
	{
		//RestAPI Code
		System.out.println("homeloan login information from API");
		System.out.println(urlname);
		System.out.println(key);
	}
}
