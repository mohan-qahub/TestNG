package TestNG_basic;

import org.testng.annotations.Test;

public class Enabled_alwaysrun {
	//enabled
	
	
	
	@Test(enabled = false)

	public void login() {
		System.out.println("login");
	}
	
	//////
	///description 
	///
	///
	///
	///
	@Test(description = "hiii chellam")
	public void search() {
		System.out.println("search_product");
	}
	@Test
	
	public void Cart() {
		System.out.println("Add_cart");
		throw new RuntimeException();
	}
	@Test(dependsOnMethods = "Cart",alwaysRun = true)
	public void logout() {
		System.out.println("logout");
	}
		

}
