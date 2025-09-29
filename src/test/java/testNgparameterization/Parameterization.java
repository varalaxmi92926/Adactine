package testNgparameterization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterization {
	
		public static WebDriver dr;
		Select ss;
		@BeforeSuite
		@Parameters({"browser","url"})
		public void openApplication(String br,String URL) {
			if(br.equals("chrome")) {
				dr = new ChromeDriver();
			}
			else if(br.equals("edge")) {
				dr = new EdgeDriver();
			}
			else if( br.equals("firefox")) {
				dr = new FirefoxDriver();
			}
			
			dr.get(URL);
			dr.manage().window().maximize();
			dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		@Test(priority=1)
		public void open() {
		WebElement ele2 = dr.findElement(By.xpath("//a[text()='Customer']"));
		ele2.click();
		}
		@Test(priority=2)
		public void action() {
		WebElement ele1 = dr.findElement(By.xpath("//a[text()='Know Your Bill']"));
		ele1.click();
		}
		@AfterSuite
		public void closeApplication() {
			dr.quit();
		

	}
}
		
		
		
		

