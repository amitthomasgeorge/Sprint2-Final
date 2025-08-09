package pom;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	
	@FindBy(xpath="//span[contains(text(),'Login/Signup')]")
	private WebElement login;
	@FindBy(xpath="//div[@class='header__icon-list']/a[@class='header__icon-wrapper tap-area hidden-pocket hidden-lap ']")
	private WebElement searchbox;
	@FindBy(name="q")
	private WebElement searchbar;
	@FindBy(xpath="//div[@class='cart-area']/a[@class='header__icon-wrapper tap-area '][1]")
	private WebElement cart;
	@FindBy(xpath="//a[@href='/pages/wishlist']")
	private WebElement wishlist;
	@FindBy(xpath="//a[@href='/collections/men'][1]")
	private WebElement mencollection;
	@FindBy(xpath="//a[text()='Polo T-Shirts'][1]")
	private WebElement polo;
//	@FindBy(xpath="//div[contains(@class,'drawer__content')]/p[contains(text(),'empty')]")
//	private WebElement cartitem;
	@FindBy(id="mj_phon_crt")
	private WebElement carticon;
	
	 public HomePage(WebDriver driver) {
		 PageFactory.initElements(driver,this);
	}
	public void search(String product) {
		searchbox.click();
		searchbar.sendKeys(product+Keys.ENTER);
	}
	public void checkWishList() {
		wishlist.click();
	}
	public void checkCart() throws Exception{
		carticon.click();
		Thread.sleep(2000);
	}
	public void createOrSignIn() {
		login.click();
	}
}
