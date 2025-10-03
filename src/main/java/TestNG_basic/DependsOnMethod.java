package TestNG_basic;

import org.testng.annotations.Test;

public class DependsOnMethod {

		@Test

		public void login() {
			System.out.println("login");
		}
		@Test(dependsOnMethods = "login")
		public void search() {
			System.out.println("search_product");
		}
		@Test(dependsOnMethods = "search")
		public void Cart() {
			System.out.println("Add_cart");
			
			//manual ha failure pandronnnnn
			
			
			//fail
			throw new RuntimeException();
		}
		//skip
		@Test(dependsOnMethods = "Cart")
		public void logout() {
			System.out.println("logout");
		}
			


	}


