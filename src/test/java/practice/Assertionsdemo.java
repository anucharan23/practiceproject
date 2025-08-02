package practice;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertionsdemo {
	
	@Test
	void title()
	{
	String exp="OrangeORM";
	String act="OrangeHRM";
	
		/*if(exp.equals(act))
		{
			System.out.println("Test is passed");
		}
		
		else
	     {
			System.out.println("Test is failed ");
		*/
	Assert.assertEquals(exp, act);
	}
	
}
