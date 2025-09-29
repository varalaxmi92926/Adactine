package com_TestCases;

import org.testng.annotations.Test;

import Com_PageObjects.BookedItinerary;
import Com_PageObjects.bookingConformation;

public class Tc_06_BookedItinerary  extends Tc_05_Bookingconfirm{
	public  BookedItinerary sh;
	@Test
	public void booking() throws Exception {
		
		sh = new BookedItinerary(driver);
		Thread.sleep(5000);
		sh.logout();
		
		
}
}


