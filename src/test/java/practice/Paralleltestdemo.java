package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Paralleltestdemo {
	WebDriver driver;
	@Test
     void chromelogin() throws InterruptedException {
	    driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.id("username")).sendKeys("anu");
		driver.findElement(By.id("password")).sendKeys("anu123");
		driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']")).click();
	
	}
	
	@Test
    void Firefoxlogin() {
	    driver=new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.id("username")).sendKeys("anu");
		driver.findElement(By.id("password")).sendKeys("anu123");
		driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']")).click();
	}
}

