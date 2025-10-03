package Group;

import org.testng.annotations.Test;

public class Group1 {
	@Test(groups = "num1")
	public void no1() {
		int phone_no = 76647424;
		int password=82829;
		System.out.println("phone"+phone_no);
		System.out.println("pass"+password);
	}
	@Test(groups = "num2")
	public void no2() {
		String mail_id = "mohan@123.com";
		int password=82829;
		System.out.println("mail_id"+mail_id);
		System.out.println("pass"+password);

	}


	}


