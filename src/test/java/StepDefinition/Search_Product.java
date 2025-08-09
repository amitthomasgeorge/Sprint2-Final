package StepDefinition;

import org.openqa.selenium.WebDriver;

import Hook.Hook;
import genericLibaries.ReadingDataPropertyFile;
import genericLibaries.WebDriverUtilities;
import io.cucumber.java.en.*;
import pom.HomePage;
public class Search_Product {
	WebDriver driver=Hook.driver;
	static ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
	WebDriverUtilities wb=new WebDriverUtilities();
	HomePage hp=new HomePage(driver);
	@Given("launch the website with Logged Account")
	public void launch_the_website_with_logged_account() throws Exception{
	    System.out.println("Logged in");
	}

	@When("click on the search and search for {string}")
	public void click_on_the_search_and_search_for(String string) throws Exception {
	    hp.search(string);
	    wb.scrollby(driver, "200");
		Thread.sleep(2000);
	}

	@Then("Products appears {string}")
	public void products_appears(String string) {
	    System.out.println("Products displayed "+string);
	}
}
