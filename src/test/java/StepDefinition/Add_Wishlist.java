package StepDefinition;
import org.openqa.selenium.WebDriver;

import Hook.Hook;
import genericLibaries.WebDriverUtilities;
import io.cucumber.java.en.*;
import pom.HomePage;
import pom.ProductPage;

public class Add_Wishlist {

	WebDriver driver=Hook.driver;
	WebDriverUtilities wb=new WebDriverUtilities();
	ProductPage pg=new ProductPage(driver);
	HomePage hp=new HomePage(driver);

@Given("Logged in website")
public void logged_in_website() {
    System.out.println("looged in");
}

@When("search for product {string}")
public void search_for_product(String string) throws Exception{
	hp.search(string);
	wb.scrollby(driver, "200");
	Thread.sleep(1000);
}

@When("click on the wishlist icon")
public void click_on_the_wishlist_icon() throws Exception{
	pg.addToWishList();
	Thread.sleep(2000);
}

@Then("added to wishlist")
public void added_to_wishlist() {
    System.out.println("added to wishlist");
}
}
