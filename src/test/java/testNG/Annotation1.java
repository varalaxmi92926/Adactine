package testNG;


	import org.testng.annotations.*;
	public class Annotation1 {
	
	//	
//		 BeforeTest
//		 5) @Test
//			@Test
//		 6) @AfterTest
		
		
		@BeforeSuite
		void login() {
			System.out.println("Login Done Successfully");
		}
		@Test
		void search() {
			System.out.println("Search Done Successfully");
		}
		@AfterSuite
		void Logout() {
			System.out.println("Logout Done Successfully");
		}

		@Test
		void select() {
			System.out.println("Select Done Successfully");
		}
	}


