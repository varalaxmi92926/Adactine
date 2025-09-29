package Com_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Selecthotel {
	public static WebDriver driver;
	
	public Selecthotel(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}


	@FindBy(id="radiobutton_3")
	WebElement btnselect;

	@FindBy(id="continue")
	WebElement btncontinue;

	public void  bselect() {
		btnselect.click();
	}	
	public void  bcontinue() {
		btncontinue.click();
	}
}