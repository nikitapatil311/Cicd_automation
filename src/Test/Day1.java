package Test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Day1 {
	
	@Test

	public void demo() {
System.out.println("Welcome");
	}
	
	@AfterTest
	
	public void demo4() {
		System.out.println("After test");
	}

	@Test
	public void demo2() {
		System.out.println("bye");
	}
	
	@BeforeTest
	
	public void demo3() {
		System.out.println("Before Test");
	}
}
