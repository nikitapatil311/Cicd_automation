package Test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Day2 {
	
	@Test

	public void Demo() {
System.out.println("i am Day 2 demo");

	}
	
	@Test

	public void Demo1() {
System.out.println("i am Day 2 demo1");

	}
	
	@BeforeMethod
	
	public void beforeMethod() {
		System.out.println("I am Before method");
	}
	
@AfterMethod
	
	public void afterMethod() {
		System.out.println("I am after method");
	}

}
