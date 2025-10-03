package TestNG.First_TestNG;

import org.testng.annotations.Test;

public class Priority {
@Test(priority = -2)
		public void mon() {
			System.out.println("monday");
		}
@Test(priority = -1)
		public void tue() {
			System.out.println("tuesday");
		}
@Test(priority = 0)
		public void wed() {
			System.out.println("wednesday");
			
		}
@Test(priority = 1,enabled = false)
		public void thur()
		{
			System.out.println("Thursday");
			
		}
@Test(priority = 2)
		public void fri() {
			System.out.println("friday");
			
		}

	}


