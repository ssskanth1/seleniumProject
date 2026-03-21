package TestNGUsage;

import org.testng.annotations.Test;

public class invocationcountTest {
	@Test (enabled = true, invocationCount = 10)
	public void test1()
	{
		System.out.println("i will be executed 10 times");
	}
	
	@Test (enabled = true, invocationCount = 6)
	public void test2()
	{
		System.out.println("i will be executed 6 times");
	}
	
	@Test (enabled = true)
	public void test3()
	{
		System.out.println("i will be executed 1 time");
	}
}
//
//@Test (enabled=true, invocationCount=10)
//public void test1()
//{
//	System.out.println("I will be executed 10 times");
//}
//
//@Test (enabled=true, invocationCount=6)
//public void test2()
//{
//	System.out.println("I will be executed 6 times");
//}
//
//@Test (enabled=true)
//public void test3()
//{
//	System.out.println("I will be executed once");
//}