package Hook;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericLibaries.ReadingDataPropertyFile;
import genericLibaries.WebDriverUtilities;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import pom.HomePage;
import pom.LoginPage;
import pom.SignUpPage;

public class Hook {
	public static WebDriver driver;
	static ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
	@Before
	public void setup(Scenario scenario) throws Exception{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		if(scenario.getSourceTagNames().contains("@LoginReq")) {
			performlogin();
		}
	}
	
	@After
	public void teardown() {
		driver.quit();
	}
	
	public static void performlogin() throws Exception{
		driver.get(rdp.getData("url"));
		HomePage hp=new HomePage(driver);
		LoginPage lp=new LoginPage(driver);
		hp.createOrSignIn();
		lp.fillform(rdp.getData("email"), rdp.getData("password"));
		
	}
}
