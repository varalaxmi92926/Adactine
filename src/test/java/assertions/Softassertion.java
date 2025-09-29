package assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.*;

public class Softassertion {
	public static WebDriver driver;
	@BeforeSuite
	public void openApplication() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(priority=1)
	public void login() throws InterruptedException {
	
		driver.findElement(By.id("username")).sendKeys("varalaxmi1992");
		driver.findElement(By.id("password")).sendKeys("Varam@1234");
		driver.findElement(By.id("login")).click();
		driver.navigate().back();
		Thread.sleep(3000);
	}
	
		@Test(priority=2)
		public void verifyforgotpassword() {
			String exp_Title = "Adactin.com-Forgot Paassword12";	//invalid
			String Act_Title = driver.getTitle();

			SoftAssert sa = new SoftAssert();

			if(exp_Title.equals(Act_Title)) {
				sa.assertTrue(true);
				System.out.println("TestCases is passed");
			}
			else {
				sa.assertTrue(false);
				System.out.println("Testcaes is failed");
			}

	 driver.findElement(By.xpath("//a[text() ='Forgot Password?']")).click();
	 driver.findElement(By.id("emailadd_recovery")).sendKeys("komalik448@gmail.com");
	 driver.findElement(By.id("Submit")).click();
	}
		@Test(priority=3)
		public void relogin() {
			
			driver.findElement(By.xpath("//a[text() ='Click here to login']")).click();
			
		}
		
		
		
}
