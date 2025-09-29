package testNG;


	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.*;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;

	public class Dataprovider {
		public static WebDriver driver;
		@BeforeSuite
		@Parameters({"browser","url"})
		public void openApplication(String br,String URL) {
			if(br.equals("chrome")) {
				driver = new ChromeDriver();
			}
			else if(br.equals("Firefox")){
				driver = new FirefoxDriver();
			}
			
			driver.get(URL);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		
		@Test(dataProvider="data")
		public void login(String user, String password) throws InterruptedException {
			driver.findElement(By.id("username")).sendKeys(user);
			driver.findElement(By.id("password")).sendKeys(password);
			driver.findElement(By.id("login")).click();
			Thread.sleep(3000);
			
		}
		
		@org.testng.annotations.DataProvider(name="data", indices= {0,1,2,3,4})
		String [][] logindata(){
		String	data[][] = {
					{"sharath","sht"},
					{"anwesh26","sht"},
					{"anwesh","anwesh26#"},
					{"anwesh26","asd "},
					{"anwesh26","anwesh26#"}
			};
		return data;
		}
		
		
		
		

	}


