package StepDefinition;

import org.openqa.selenium.WebDriver;
import Hook.Hook;
import genericLibaries.ReadingDataPropertyFile;
import io.cucumber.java.en.*;
import pom.HomePage;
import pom.LoginPage;
public class Login_in {

	WebDriver driver=Hook.driver;
	static ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
	HomePage hp=new HomePage(driver);
	LoginPage lp=new LoginPage(driver);
	
	@Given("lauch the browser")
	public void lauch_the_browser() throws Exception{
	   driver.get(rdp.getData("url"));
	}

	@When("click on the signup or login link text")
	public void click_on_the_signup_or_login_link_text() {
		hp.createOrSignIn();
	}

	@When("enter the email and password click login button")
	public void enter_the_email_and_password_click_login_button() throws Exception {
		  lp.fillform(rdp.getData("email"), rdp.getData("password"));
	}

	@Then("Homepage with user account displayed")
	public void homepage_with_user_account_displayed() {
	   System.out.println("Logged in");
	}

}
