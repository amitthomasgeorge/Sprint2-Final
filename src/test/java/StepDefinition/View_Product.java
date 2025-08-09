package StepDefinition;

import org.openqa.selenium.WebDriver;
import Hook.Hook;
import genericLibaries.WebDriverUtilities;
import io.cucumber.java.en.*;
import pom.HomePage;
import pom.ProductPage;
public class View_Product {
	WebDriver driver=Hook.driver;
	WebDriverUtilities wb=new WebDriverUtilities();
	ProductPage pg=new ProductPage(driver);
	HomePage hp=new HomePage(driver);
	@Given("Loggedin website")
	public void loggedin_website() {
	    System.out.println("Logged in");
	}

	@When("search for {string}")
	public void search_for(String string) throws Exception{
		hp.search(string);
		wb.scrollby(driver, "200");
		Thread.sleep(1000);
	}

	@When("click on the second product and add to wishlist and cart")
	public void click_on_the_second_product_and_add_to_wishlist_and_cart() throws Exception{
		pg.productview();
		Thread.sleep(2000);
	}

	@Then("added successfully")
	public void added_successfully() {
	    System.out.println("added successfully to wishlist and cart");
	}

}
