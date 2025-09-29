package groupingTestcases;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;


    public class Groupingtestcases {
	
	public static WebDriver driver;

	@BeforeSuite
	public void OpenApplication() {
		driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}

		@Test(priority=1, groups={"Regression"})
		public void method1() throws Exception {
			WebElement ele1 =driver.findElement(By.xpath("//span[@class='plus']"));
			Thread.sleep(3000);
			ele1.click();
		}

		@Test(priority=2, groups= {"Regression"})
		public void method2() throws InterruptedException {
			WebElement ele2 =driver.findElement(By.xpath("//span[@class='plus']"));
			//Thread.sleep(3000);
			ele2.click();
			Thread.sleep(3000);
		}
		@Test(priority=3, groups= {"Regression","Retesting"})
		public void method3() {
			WebElement ele4 =driver.findElement(By.xpath("//input[@id='c_bf_1']"));
			ele4.click();
		}
		@Test(priority=4, groups= {"Regression","Retesting"})
		public void method4() throws InterruptedException {
			WebElement ele5 =driver.findElement(By.xpath("//span[@class='plus']"));
			//Thread.sleep(3000);
			ele5.click();
			Thread.sleep(3000);
		}
		@Test(priority=5, groups= {"Retesting"})
		public void method5() throws InterruptedException {
			WebElement ele6 =driver.findElement(By.xpath("//input[@id='c_io_6']"));
			//Thread.sleep(3000);
			ele6.click();
			Thread.sleep(3000);
		}

		@Test(priority=6, groups= {"Retesting"})
		public void method6() throws InterruptedException {
			WebElement ele7 =driver.findElement(By.xpath("//span[@class='plus']"));
			Thread.sleep(3000);
			ele7.click();
		}
		@Test(priority=7, groups= {"Regression","Retesting"})
		public void method7() throws InterruptedException {
			WebElement ele8 =driver.findElement(By.xpath("//input[@id='c_bf_3']"));
			Thread.sleep(3000);
			ele8.click();
		}
		@Test(priority=8, groups= {"smoke"})
		public void method8() throws InterruptedException {
			WebElement ele9 =driver.findElement(By.xpath("//span[@class='plus']"));
			Thread.sleep(3000);
			ele9.click();
		}
		@Test(priority=9, groups= {"smoke","sanity"})
		public void method9() throws InterruptedException {
			WebElement ele11 =driver.findElement(By.xpath("//span[@class='plus']"));
			Thread.sleep(3000);
			ele11.click();
		}
		@Test(priority=10, groups= {"smoke","sanity"})
		public void method10() throws InterruptedException {
			WebElement ele =driver.findElement(By.xpath("//input[@id='c_bf_4']"));
			Thread.sleep(3000);
			ele.click();
		}



	}


