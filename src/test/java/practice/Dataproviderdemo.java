package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataproviderdemo {
	WebDriver driver;
	@Test(dataProvider="getdata")
     void login(String user,String pass) throws InterruptedException {
	    driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("username")).sendKeys(user);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']")).click();


	}
	@DataProvider
	Object[][]getdata()
	{
	
	Object[][]data=new Object[2][2];
	{
		data[0][0]="kumar";
		data[0][1]="abc123";	
		data[1][0]="shiva";	
		data[1][1]="Xyz123";
		
		return data;
	}
	

	}
}
