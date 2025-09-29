package com_TestCases;


	import org.testng.annotations.Test;

	import Com_PageObjects.SearchHote_PO;
	import Com_ReUsability.BaseClass;

	public class Tc_02_searchHotel extends Tc_01_LoginFunctionality{
		
		public SearchHote_PO sh;
		@Test
		public void searchhotel() {
			sh = new SearchHote_PO(driver);
			sh.setLocation();
			sh.setNoOfRooms();
			sh.checkindate();
			sh.checkoutdate();
			sh.setAdultperroom();
			sh.btnsearch();
			
		}

	}


