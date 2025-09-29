package parallel;


import java.time.Duration;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;

public class Paralleltesting {

	public static WebDriver driver;
	@BeforeTest
	public void openApplication() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
	@Test(priority=1)
	public void element () throws InterruptedException {
		WebElement ele1 =driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));


		Actions ac = new Actions(driver);
		ac.doubleClick(ele1).build().perform();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
	}
	@AfterTest
	public void closeApplication() {
		driver.quit();
	}


	}	

	



