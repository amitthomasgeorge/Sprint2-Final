package genericLibaries;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import pom.HomePage;
import pom.LoginPage;


public class Base {
	
	public WebDriver driver;
	public ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
	@BeforeClass
	public void openApp() throws FileNotFoundException, IOException {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(rdp.getData("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
	}
	
	@BeforeMethod
	public void loginaccount(Method method) throws Exception{
		if(method.getName().equals("signUp"))
			return;
		LoginPage lp=new LoginPage(driver);
		ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
		HomePage hp=new HomePage(driver);
		hp.createOrSignIn();
		lp.fillform(rdp.getData("email"), rdp.getData("password"));
	}
	
	@AfterClass
	public void closeApp()
	{
		driver.quit();
	}
}
