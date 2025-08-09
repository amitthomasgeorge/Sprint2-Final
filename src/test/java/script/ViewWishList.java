package script;


import org.testng.annotations.Test;

import genericLibaries.Base;
import pom.HomePage;


public class ViewWishList extends Base{
	
	
	@Test
	public void viewWishList() throws Exception{
		HomePage hp=new HomePage(driver);
		hp.checkWishList();
		Thread.sleep(2000);
		
	}
	
}
