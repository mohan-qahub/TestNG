package TestNG_basic;

import org.testng.annotations.Test;

public class Priority {

		@Test(priority = 2)

		public void login() {
			System.out.println("login");
		}
		@Test(priority = 1)
		public void search() {
			System.out.println("search_product");
		}
		@Test(priority = 0)
		public void Cart() {
			System.out.println("Add_cart");
		}
		@Test(priority = -1)
		public void logout() {
			System.out.println("logout");
		}
			

	}


