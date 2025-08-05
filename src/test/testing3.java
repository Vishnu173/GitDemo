package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class testing3 {

	@BeforeClass
    public void beforeclass()
	
	{
		//Selenium
		System.out.println("I'll execute before testing3 class");
	}
	
	@AfterClass
    public void afterclass()
	
	{
		//Selenium
		System.out.println("I'll execute after testing3 class");
	}
	
	@Test(dataProvider = "GetData")
	public void Weblogincarloan(String usrnme, String pwd)
	
	{
		//Selenium
		System.out.println("carloan login information from web");
		System.out.println(usrnme);
		System.out.println(pwd);
	}
	
	@Test
	public void Mobilelogincarloan()
	{
		//Appium
		System.out.println("carloan login information from mobile");
	}
	
	@Test(timeOut = 4000)
	public void MobileSignincarloan()
	{
		//Appium
		System.out.println("carloan signin information from mobile");
	}
	
	@BeforeSuite
	public void BfSuite()
	{
		//Appium
		System.out.println("I am the 1st number");
	}
	
	@Test(enabled = false)
	public void MobileSignoutcarloan()
	{
		//Appium
		System.out.println("carloan signout information from mobile");
	}
	
	@Parameters({"URL"})
	@Test
	public void IossigninCarloan(String urlname)
	{
		//Appium
		System.out.println("carloan signin information from ios");
		System.out.println(urlname);
	}
	
	@Test(dependsOnMethods = {"IossigninCarloan"})
	public void LoginAPIcarloan()
	{
		//RestAPI Code
		System.out.println("carloan login information from API");
	}

@DataProvider
public Object[][] GetData()
{
	//1st combination with username and password - Good credit history - row
	//2nd combination with username and password - no credit history
	//2nd combination with username and password - Frudulent credit history
	                             // defining a multidimensional array
    Object[][] data = new Object[3][2];
    data[0][0] = "firstset@gmail.com";
    //rows are nothing but credit history records - 3 rows ; 3 combinations
    data[0][1] = "12345";
    //columns are nothing but values for that particular combination
    data[1][0] = "second@gmail.com";
    data[1][1] = "67890";
    data[2][0] = "third@gmail.com";
    data[2][1] = "99999";
    	
    return data;
    
}

}
