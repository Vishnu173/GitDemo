package test;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class testNGbasics {

	@Test
	public void Demo()
	{
		System.out.println("Hi"); //automation code can be written inside.
		Assert.assertTrue(false);
	}
	
	@AfterSuite
	public void AfSuite()
	{
		System.out.println("I am the last number"); //automation code can be written inside.
	}
	
	@Test(groups= {"Smoke"})
	public void Secondcase()
	{
		System.out.println("Hello");
	}
}
