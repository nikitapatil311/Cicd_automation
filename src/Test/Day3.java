package Test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Day3 {
@Test
	public void carLoanWeb() {
		System.out.println("web carLoan Testcase");}
@Test
		public void carLoanMobile() {
			System.out.println("Mobile carloan Testcase");
			}
@Test
			public void carLoanApi() {
				System.out.println("Api carLoan Testcase");
				
			}

@Test

public void mobileLogin() {
	System.out.println("mobile login  Testcase");
}

@BeforeSuite

public void bfsuite() {
	System.out.println("i am before suite");
}

@AfterSuite

public void afsuite() {
	System.out.println("I am after suite");
}
	
	@Test

	public void mobileCart() {
		System.out.println("mobile Cart  Testcase");
	
}
	
	@Test

	public void mobileLogout() {
		System.out.println("mobile logout  Testcase");
	
}
	
	


	

}
