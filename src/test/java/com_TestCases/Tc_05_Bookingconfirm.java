package com_TestCases;

import org.testng.annotations.Test;


import Com_PageObjects.bookingConformation;

public class Tc_05_Bookingconfirm extends Tc_04_BookAhotel  {
	
	public  bookingConformation sh;
	@Test
	public void booking() throws Exception {
		
		sh = new  bookingConformation (driver);
		Thread.sleep(3000);
		sh.myitinerary();
		
		
}
}