package Com_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class bookingConformation {



	public static WebDriver driver;
	Select sc;
	public bookingConformation(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}
	@FindBy(id="my_itinerary")
	WebElement btnitinerary;

	public void  myitinerary() {
		btnitinerary.click();
	}

}



