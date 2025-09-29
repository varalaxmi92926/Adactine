package testNgPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



public class Prioritization {
	public static WebDriver driver;
	public static Select ss;
	@BeforeClass
	public void OpenApplication() {
		driver = new ChromeDriver();
		driver.get("https://letcode.in/dropdowns");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	@Test(priority=4)
	public void fruits() {
		WebElement e = driver.findElement(By.id("fruits"));//1
		ss = new Select(e);
		ss.selectByVisibleText("Orange");

	}
	@Test(priority=3)
	public void hero() {
	List<WebElement> list= driver.findElements(By.xpath("//select[@id='superheros']//option"));//2

	int size=list.size();

	for (int i=0;i<=size-1;i++)
	{
		String value = list.get(i).getText();

		if (value.equals("Supergirl"))
		
			list.get(i).click();
		}
	}
	
	@Test(priority=1)
	public void lang() {
	WebElement ele=driver.findElement(By.id("lang"));//3
	ele.click();
	ss = new Select(ele);
	ss.selectByValue("py");
}
    @Test(priority=2)
    public void country() {
      WebElement el = driver.findElement(By.id("country"));
      ss=new Select(el);
      ss.selectByValue("India");
      System.out.println("India");
    }
      
      @AfterClass

   public void stop() {
	driver.close();
}


}
