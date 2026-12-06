package testing;

import org.testng.Assert;
import org.testng.annotations.Test;

import Utility.baseclass;

public class Logintest  extends baseclass {
	
	@Test
	public void Logintestpage(){
	

	lp.loginToApplication(
	    p.getProperty("username"),
	    p.getProperty("password")
	);

}
}