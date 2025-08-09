package script;

import org.testng.annotations.Test;

import genericLibaries.Base;
import genericLibaries.ReadingDataPropertyFile;
import genericLibaries.WebDriverUtilities;
import pom.HomePage;
import pom.ProductPage;

public class ViewProduct extends Base{
	
	
	@Test
	public void productsearch() throws Exception {
		WebDriverUtilities wb=new WebDriverUtilities();
		ProductPage pg=new ProductPage(driver);
		HomePage hp=new HomePage(driver);
		ReadingDataPropertyFile rdp=new ReadingDataPropertyFile();
		hp.search(rdp.getData("product"));
		wb.scrollby(driver, "200");
		Thread.sleep(1000);
		pg.productview();
		Thread.sleep(1000);
	}
}
