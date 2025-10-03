package Group;

import org.testng.annotations.Test;

public class g2 {
	@Test(groups = "num2")

	public void no2() {
		String mail_id = "mohan@123.com";
		int password=82829;
		System.out.println("mail_id"+mail_id);
		System.out.println("pass"+password);

	}
}
