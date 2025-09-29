package testNG;




import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Prioritization {

	private static final boolean flase = false;
	public static WebDriver driver;
	@BeforeClass
	public void OpenApplication() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

	}

	@Test(priority=3)
	public void forgot() {
		driver.findElement(By.xpath("//*[text()='Forgot Password?']")).click();
		driver.findElement(By.id("emailadd_recovery")).sendKeys("qwertyu");

		driver.navigate().back();
	}

	@Test(priority=2)
	public void Login() throws InterruptedException {
		driver.findElement(By.id("username")).sendKeys("anwesh");
		driver.findElement(By.id("password")).sendKeys("anwesh26");
		driver.findElement(By.id("login")).click();
		Thread.sleep(3000);
	}

	@Test(enabled=false)
	public void Registration() {
		driver.findElement(By.xpath("//*[text()='New User Register Here']")).click();

		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("abc");
		driver.findElement(By.id("password")).sendKeys("mnb");
		driver.findElement(By.id("re_password")).sendKeys("poi");
		driver.findElement(By.id("full_name")).sendKeys("qwer");
		driver.findElement(By.id("email_add")).sendKeys("ujm");

		driver.navigate().back();

	}


	@AfterClass
	public void closeApplication() {
		driver.close();
	}


}
