package LearningTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class LearnFlags {
	
	@Test(priority = 0)
	public void add()
	{
		Reporter.log("add",true);
	}
	
	@Test(priority = -100)
	public void delete()
	{
		Reporter.log("delete",true);

	}
	
	@Test(priority = 0)
	public void update()
	{
		Reporter.log("update",true);

	}

}
