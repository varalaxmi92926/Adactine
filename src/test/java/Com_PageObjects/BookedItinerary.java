package Com_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BookedItinerary {

		public static WebDriver driver;
		Select sc;
		public BookedItinerary(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);

		}
		@FindBy(id="logout")
		WebElement btnlogout;
		
		public void  logout() {
			btnlogout.click();
		}

}




