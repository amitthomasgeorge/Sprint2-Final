package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy(id="customer[email]")
	private WebElement email;
	@FindBy(id="customer[password]")
	private WebElement pass;
	@FindBy(xpath="//div[@class='login_form_no']/button[@is='loader-button']")
	private WebElement loginbtn;
	@FindBy(xpath="//a[text()='Sign Up']")
	private WebElement signup;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void fillform(String emails,String passwords) throws Exception{
		email.sendKeys(emails);
		pass.sendKeys(passwords);
		loginbtn.click();
		Thread.sleep(2000);
	}
	
	public void signIn() {
		signup.click();
	}
	
}
