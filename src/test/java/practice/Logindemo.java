package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Logindemo {
	WebDriver driver;
	@BeforeClass(alwaysRun=true)
	
	
void set() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
	
}

	
	@Test(priority=1,groups="Smoke")
void test1() {
		driver.findElement(By.id("username")).sendKeys("abc");
		driver.findElement(By.id("password")).sendKeys("abc");
	
}
	
@Test(priority=0, groups="Regression")	
void test2() {
	driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']")).click();
	
}

@AfterClass(alwaysRun=true)

void teardown() {
	driver.close();
}
}
