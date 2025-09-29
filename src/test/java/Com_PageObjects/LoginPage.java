package Com_PageObjects;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPage {
		//loginpage is divided into 3 parts
		
		public static WebDriver driver;		//remote Driver
//		1) Constructor
		public LoginPage(WebDriver driver) {	//local Driver
			this.driver = driver;	//ambiguity issues
			PageFactory.initElements(driver, this);
		}
		
//		2) Identify the Elements
		
//		WebElement username= driver.findelement(By.id("username"));
		@FindBy(id="username") 
		WebElement txtUsername;
		
		@FindBy(id="password")
		WebElement txtpassword;
		
		@FindBy(id="login")
		WebElement btnLogin;
		
		
//		3  create an Actions
		
		public void setusernmae() {
			txtUsername.sendKeys("Sharath12");
		}
		
		public void setpassword() {
			txtpassword.sendKeys("G7XJ03");
		}
		
		public void clicklogin() {
			btnLogin.click();
		}

	}



