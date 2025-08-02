package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Logintutorialsninj {

	WebDriver driver;
	@BeforeClass
	
void set() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
}

	
	@Test
void test1() {
		driver.findElement(By.id("input-email")).sendKeys("cha123@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("cha123");
	
}
	
@Test	
void test2() {
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
}

@AfterClass
void teardown() {
	driver.close();
}
}


