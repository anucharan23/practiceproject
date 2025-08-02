package practice;

import org.testng.annotations.Test;

public class Firstclass1 {
	
	@Test(priority=0)
	void xyz(){
		
	System.out.println("This is first test");	
	}
	
	@Test(priority=1)
void ghi(){
	System.out.println("This is second test");
		
	}
	
@Test(priority=-2)
void def(){
	System.out.println("This is third test");
	
}
@Test(priority=2)

void abc(){
	System.out.println("This is fourth test");
	
}

}
