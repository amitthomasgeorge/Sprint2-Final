package script;



import org.testng.annotations.Test;

import genericLibaries.Base;
import genericLibaries.ReadingDataPropertyFile;
import genericLibaries.WebDriverUtilities;
import pom.HomePage;
import pom.LoginPage;
import pom.SignUpPage;

public class SigninAccount extends Base{
	@Test
	public void signUp() throws Exception {
		HomePage hp=new HomePage(driver);
		LoginPage lp=new LoginPage(driver);
		SignUpPage sp=new SignUpPage(driver);
		ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
		WebDriverUtilities wb=new WebDriverUtilities();
		hp.createOrSignIn();
		lp.signIn();
		sp.addDetails(rdp.getData("first"),rdp.getData("last"), rdp.getData("birth"), rdp.getData("email"), rdp.getData("mobile"), rdp.getData("password"));
		wb.dropDown(sp.getGender(),rdp.getData("gender"));
		sp.createAccount();
	}
	
}
