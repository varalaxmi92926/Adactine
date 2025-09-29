package assertions;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;

import org.testng.Assert;
import org.testng.annotations.*;
public class Hardassertion {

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

		driver.findElement(By.id("username")).sendKeys("anwesh26");
		driver.findElement(By.id("password")).sendKeys("anwesh26#");
		driver.findElement(By.id("login")).click();
		driver.navigate().back();
		Thread.sleep(3000);
	}

	@Test(priority=2)
	public void verifyforgotpassword() throws InterruptedException {
		driver.findElement(By.xpath("//a[text() ='Forgot Password?']")).click();
		Thread.sleep(3000);
		//String Exp_Titile = "Adactin.com-Forgot Password";
		String Exp_Titile = "Adactin.com - Forgot Password";//valid
		String Act_Title = driver.getTitle();

		if(Exp_Titile.equals(Act_Title)) {
			Assert.assertTrue(true);
			System.out.println("TC is passed");
		}
		else{
			System.out.println("Tc is failed");
			Assert.assertTrue(false);

		}

		//driver.findElement(By.xpath("//a[text() ='Forgot Password?']")).click();
		driver.findElement(By.id("emailadd_recovery")).sendKeys("komalik448@gmail.com");
		driver.findElement(By.id("Submit")).click();
	}
	@Test(priority=3)
	public void relogin() {

		driver.findElement(By.xpath("//a[text() ='Click here to login']")).click();

	}
}































