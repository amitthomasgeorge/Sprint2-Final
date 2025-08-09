package StepDefinition;

import pom.HomePage;

import org.openqa.selenium.WebDriver;

import Hook.Hook;
import io.cucumber.java.en.*;
public class View_Wishlist {
	WebDriver driver=Hook.driver;
	HomePage hp=new HomePage(driver);
	
	@Given("open Logged in website")
	public void open_logged_in_website() {
		System.out.println("Logged in");
	}
	@When("click on the wishlist icon in the homepage")
	public void click_on_the_wishlist_icon_in_the_homepage() throws Exception{
		hp.checkWishList();
		Thread.sleep(2000);
	}
	@Then("displays the products")
	public void displays_the_products() {
	    System.out.println("Wishlist displayed");
	}
}
