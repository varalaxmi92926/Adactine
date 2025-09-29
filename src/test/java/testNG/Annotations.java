package testNG;


import org.testng.annotations.*;

public class Annotations {

	@BeforeSuite
	public void method1() {
		System.out.println("M1 has executed");
	}
	@BeforeMethod	
	public void method2() {
		System.out.println("M2has executed");
	}
	@BeforeClass
	public void method3() {
		System.out.println("M3 has executed");
	}
	@BeforeTest
	public void method4() {
		System.out.println("M4 has executed");
	}
	@AfterSuite
	public void method5() {
		System.out.println("M5 has executed");

	}
	@AfterTest
	public void method6() {
		System.out.println("M6 has executed");	
	}
	@AfterClass
	public void method7() {
		System.out.println("M7 has executed");

	}
	@AfterMethod
	public void method8() {
		System.out.println("M8 has executed");
	}
	@Test
	public void method9() {
		System.out.println("M9 has executed");
	}

}


