package com_TestCases;

import org.testng.annotations.Test;

import Com_PageObjects.BookAhotel;
import Com_PageObjects.Selecthotel;

public class Tc_04_BookAhotel extends Tc_03_selecthotel{
	public BookAhotel b;
	@Test
	public void bookAhotel() throws InterruptedException {
		b= new BookAhotel(driver);
		
		b.firstname();
		b.lastname();
		b.address();
		b.cc_num();
		b.cc_type();
		b.month();
		b.year();
		b.cvv_num();
        b.booknow();
		Thread.sleep(3000);
	}
}
	


