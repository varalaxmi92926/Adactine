package Com_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BookAhotel {
	
	public static WebDriver driver;
		Select sc;
		public BookAhotel(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);

		}

		@FindBy(id="first_name")
		WebElement txtfirstname;

		@FindBy(id="last_name")
		WebElement txtlastname;

		@FindBy(id="address")
		WebElement txtbillingaddress;

		@FindBy(id="cc_num")
		WebElement txtcreditno;

		@FindBy(id="cc_type")
		WebElement drpcardtype;

		@FindBy(id="cc_exp_month")
		WebElement drpmonth;

		@FindBy(id="cc_exp_year")
		WebElement drpyear;

		@FindBy(id="cc_cvv")
		WebElement txtcvvno;

		@FindBy(id="book_now")
		WebElement btnbooknow;


		public void firstname() {
			txtfirstname.sendKeys("varalaxmi");

		}

		public void lastname() {
			txtlastname.sendKeys("mungara");
		}

		public void address() {
			txtbillingaddress.sendKeys("Hyderabad");
		}

		public void cc_num() {
			txtcreditno.sendKeys("1234567891234567");
		}

		public void cc_type() {
			sc = new Select(drpcardtype);
			sc.selectByIndex(2);
		}

		public void month() {
			sc = new Select(drpmonth);
			sc.selectByIndex(8);
		}
		public void year() {
			sc = new Select(drpyear);
			sc.selectByIndex(14);
		}

		public void cvv_num() {
			txtcvvno.sendKeys("12345678");

		}

		public void  booknow() {
			btnbooknow.click();
		}
		
	}


		
	

	
		
	
	






