package testNgPractice;

import org.testng.annotations.*;

public class Annotations {
	
   @BeforeMethod 
	public void locations() {
	   System.out.println("List of locations identified");
   }
   @BeforeMethod 
   public void hotels() {
	   System.out.println("List of hotels identified");
}
   @BeforeTest 
   public void towns() {
	   System.out.println("List of towns identified");
}  
   
   @BeforeClass 
   public void rooms() {
	   System.out.println("no  of rooms identified");
}
   @Test 
   public void names() {
	   System.out.println("List of names identified");
}
   
}