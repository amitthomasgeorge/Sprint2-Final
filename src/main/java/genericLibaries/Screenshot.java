package genericLibaries;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
		public void takeScreenShot(WebDriver driver,String paths) throws IOException {
			TakesScreenshot ts=(TakesScreenshot) driver;
			File src=ts.getScreenshotAs(OutputType.FILE);
			File dest=new File(AutoConstant.photopath+paths);
			FileUtils.copyFile(src, dest);	
		}
}
