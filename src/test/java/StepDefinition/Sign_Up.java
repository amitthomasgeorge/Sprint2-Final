package StepDefinition;

import org.openqa.selenium.WebDriver;
import Hook.Hook;
import genericLibaries.ReadingDataPropertyFile;
import genericLibaries.WebDriverUtilities;
import io.cucumber.java.en.*;
import pom.HomePage;
import pom.LoginPage;
import pom.SignUpPage;

public class Sign_Up {

	WebDriver driver=Hook.driver; 
	static ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
    HomePage hp=new HomePage(driver);
	LoginPage lp=new LoginPage(driver);
	SignUpPage sp=new SignUpPage(driver);
	WebDriverUtilities wb=new WebDriverUtilities();

@Given("go to shopping website")
public void go_to_shopping_website() throws Exception {
    driver.get(rdp.getData("url"));
}

@When("click on the signup link text")
public void click_on_the_signup_link_text() {
	hp.createOrSignIn();
	lp.signIn();
	
}

@When("enter the credentials")
public void enter_the_credentials() throws Exception{
	sp.addDetails(rdp.getData("first"),rdp.getData("last"), rdp.getData("birth"), rdp.getData("email"), rdp.getData("mobile"), rdp.getData("password"));
	wb.dropDown(sp.getGender(),rdp.getData("gender"));
}

@When("click on the sign up button")
public void click_on_the_sign_up_button() {
	sp.createAccount();
}

@Then("redirect to homepage")
public void redirect_to_homepage() {
 System.out.println("Account created");
}

}
