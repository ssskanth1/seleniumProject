package TestNGUsage;

import org.testng.annotations.Test;

public class dependsOnMethodsTest {
	@Test
	public void login() {
		System.out.println("Logged in");
		
		//this is failed..your dashboard test will be skipped
	}
	
	@Test(dependsOnMethods="login")
	public void dashboard() {
		System.out.println("I am dependant on login test");	
	}
}
