package com_TestCases;


	import org.testng.annotations.Test;

	import Com_PageObjects.LoginPage;
	import Com_ReUsability.BaseClass;

	public class Tc_01_LoginFunctionality extends BaseClass {
		
		public LoginPage lp;
		@Test
		public void loginp() {
			lp = new LoginPage(driver);
			lp.setusernmae();
			lp.setpassword();
			lp.clicklogin();
		}

	}


