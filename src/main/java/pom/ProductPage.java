package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	@FindBy(xpath="//*[@id=\"facet-main\"]/product-list//product-item//a[1]")
	private WebElement addFirstProduct;
	@FindBy(xpath="//*[@id=\"facet-main\"]/product-list//product-item[2]")
	private WebElement viewProduct;
	@FindBy(xpath="//div[@class='filts-wishlist-product-style flits-wishlist-button-style ']")
	private WebElement addwishList;
	@FindBy(id="AddToCart")
	private WebElement cart;
	@FindBy(xpath="//button[@title='Close']")
	private WebElement closebtn;
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	


	public WebElement getViewProduct() {
		return viewProduct;
	}



	public void addToWishList() {
		addFirstProduct.click();
	}
	
	public void productview() throws Exception{
		viewProduct.click();
		Thread.sleep(2000);
		addwishList.click();
		Thread.sleep(2000);
		cart.click();
		Thread.sleep(4000);
		closebtn.click();
	}
	
}
