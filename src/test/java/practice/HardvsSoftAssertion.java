package practice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardvsSoftAssertion {
@Test
	
	/*void Hardasertiondemo()
	{
		System.out.println("Test 1");
		System.out.println("Test 2");
		
		Assert.assertEquals(1, 2);
		
		System.out.println("Test 3");
		System.out.println("Test 4");

	}30
*/
 void Softasertiondemo()
{
	System.out.println("Test 1");
	System.out.println("Test 2");
	
	SoftAssert sa =new SoftAssert();
	sa.assertEquals(1,2);
	
	System.out.println("Test 3");
	System.out.println("Test 4");
	
	sa.assertAll();


}

}
