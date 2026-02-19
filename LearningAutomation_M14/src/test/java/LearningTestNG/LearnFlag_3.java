package LearningTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class LearnFlag_3 {
	
	@Test(enabled = false,invocationCount = 5)
	public void m1()
	{
		Reporter.log("m1");
	}
	
	@Test(dependsOnMethods = "m1",enabled = true,invocationCount = 3)
	public void m2()
	{
		Reporter.log("m2");

	}

}
