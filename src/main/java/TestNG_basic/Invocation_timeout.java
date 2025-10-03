package TestNG_basic;

import org.testng.annotations.Test;

public class Invocation_timeout {
	@Test(invocationCount = 5,invocationTimeOut = 5000)

	public void login() {
		System.out.println("login");
	}
	@Test
	public void search() {
		System.out.println("search_product");
	}
	@Test
	public void Cart() {
		System.out.println("Add_cart");
	}
	@Test
	public void logout() {
		System.out.println("logout");
	}
		

}
