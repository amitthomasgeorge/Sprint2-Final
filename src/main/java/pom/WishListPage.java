package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WishListPage {

	@FindBy(id="flits-wishlist-product-list")
	private WebElement wishpage;
	
	public WishListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getWishpage() {
		return wishpage;
	}
	
	
}
