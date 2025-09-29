package testNgPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class DependsOnmethods {
	public static WebDriver driver;
	@BeforeSuite
	public void openApplication() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebElement ele=	driver.findElement(By.id("APjFqb"));
		ele.sendKeys("apspdcl");
		ele.submit();
		

		driver.get("https://apspdcl.in/digital_payment.php");
		Thread.sleep(2000);
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@Test
	public void customer() {
	  WebElement ele2 = driver.findElement(By.xpath("//a[text()='Customer']"));
	  ele2.click();

}
	@Test(dependsOnMethods = {"customer"})
	public void bill() {
      WebElement ele1 = driver.findElement(By.xpath("//a[text()='Know Your Bill']"));
      ele1.click();
      
}
	@Test(dependsOnMethods= {"bill"})
	public void info() {
      //WebElement ele = driver.findElement(By.xpath("//input[@id='mobile']"));
     // ele.sendKeys("9875665670");
      //ele.click();
      WebElement ele1 = driver.findElement(By.xpath("//input[@id='uscno']"));
      
      ele1.click();
      ele1.sendKeys("1234567891234");
      WebElement ele3 = driver.findElement(By.xpath("//input[@id='ans']"));
      ele3.click();
      ele3.sendKeys("23");
      WebElement ele4 = driver.findElement(By.xpath("//input[@class='btn btn-primary btn-lg btn-block']"));
      ele4.click();
	}
	
}
	
	
	
	