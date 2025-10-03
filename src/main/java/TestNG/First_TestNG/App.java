package TestNG.First_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class App {
	@Test
public void hello() {
	WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		
		WebElement username=driver.findElement(By.name("username"));
		username.sendKeys("moni_npj_16");
		
	
		
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys("Moni@1234");
		
		WebElement Login=driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[3]/button/div"));
		Login.click();
		
		
		
		
		
		
		
		
		driver.quit();
		  }
}
