package com_TestCases;

import org.testng.annotations.Test;

import Com_PageObjects.Selecthotel;

public class Tc_03_selecthotel extends Tc_02_searchHotel{
	
	public Selecthotel sc;
	@Test
	public void selecthotel() {
		sc = new Selecthotel(driver);
		
		sc.bselect();
		sc.bcontinue();
	}
}
