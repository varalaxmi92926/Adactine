package testNG;


	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;
	import org.testng.annotations.*;
	import org.testng.asserts.SoftAssert;

	public class Softassertion {

		public static WebDriver driver;
		Select ss;
		@BeforeSuite
		public void openApplication() {
			driver = new ChromeDriver();
			driver.get("https://adactinhotelapp.com/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		@Test(priority=1)
		public void login() throws InterruptedException {
			driver.findElement(By.id("username")).sendKeys("anwesh26");
			driver.findElement(By.id("password")).sendKeys("anwesh26#");
			driver.findElement(By.id("login")).click();
			Thread.sleep(3000);
		}

		@Test(priority=2)
		public void verifyTheSearchHotel() {
//			String exp_Title = "Adactin.com - Search Hotel12"; //invalid 
			String exp_Title = "Adactin.com - Search Hotel";	//valid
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

			WebElement location = driver.findElement(By.id("location"));

			ss = new Select(location);
			ss.selectByIndex(2);

			WebElement hotels = driver.findElement(By.id("hotels"));
			ss = new Select(hotels);
			ss.selectByVisibleText("Hotel Sunshine");

			WebElement numOfRooms = driver.findElement(By.id("room_nos"));
			ss = new Select(numOfRooms);
			ss.selectByValue("5");

			WebElement CheckIn = driver.findElement(By.id("datepick_in"));
			CheckIn.sendKeys("12/09/2025");

			WebElement CheckOut = driver.findElement(By.id("datepick_out"));
			CheckOut.sendKeys("16/09/2025");

			WebElement Adultperroom = driver.findElement(By.id("adult_room"));
			ss = new Select(Adultperroom);
			ss.selectByIndex(2);

			driver.findElement(By.id("Submit")).click();

		}

}
