package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPage {

	@FindBy(id="customer[first_name]")
	private WebElement firstname;
	@FindBy(id="customer[last_name]")
	private WebElement lastname;
	@FindBy(id="dob")
	private WebElement dob;
	@FindBy(id="customer[email]")
	private WebElement email;
	@FindBy(id="phone")
	private WebElement phone;
	@FindBy(id="gender")
	private WebElement gender;
	@FindBy(name="customer[password]")
	private WebElement pass;
	@FindBy(id="submit-button")
	private WebElement create;
	
	public SignUpPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void addDetails(String first,String last,String birth,String emails,String phoneno,String passwords)
	{
		firstname.sendKeys(first);
		lastname.sendKeys(last);
		dob.sendKeys(birth);
		email.sendKeys(emails);
		phone.sendKeys(phoneno);
		pass.sendKeys(passwords);
	}
	public void createAccount() {
		create.click();
	}
	public WebElement getGender() {
		return gender;
	}
	
}
