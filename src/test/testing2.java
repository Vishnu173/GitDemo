package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testing2 {

	@AfterTest
    public void Final()
	
	{
		System.out.println("I will execute last");
	}
	
	
	@Test(groups= {"Smoke"})
	public void Demo2()
	
	{
		System.out.println("Demo");
	}
	
	@BeforeTest
	public void prerequisite()
	{
		System.out.println("I will execute first");
	}
}
