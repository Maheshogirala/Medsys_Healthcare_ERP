package Base;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;



public class TcBase {
   public static WebDriver driver;
   public static ResourceBundle rb;
   
	@BeforeSuite
	@Parameters({"browser"})
	   public void Open_URL(String browser) {
		
		if(browser.equals("Chrome")) {
		driver = new ChromeDriver();
		driver.get("https://healthcare.w3testing.com/site/login");//https://healthcare.w3testing.com/
		driver.manage().window().maximize();
		}else {
			driver = new EdgeDriver();
			driver.get("https://healthcare.w3testing.com/site/login");//https://healthcare.w3testing.com/
			driver.manage().window().maximize();
		}
		rb=ResourceBundle.getBundle("config");
	}
	
	@AfterSuite
	public void close_URL() {
		driver.close();
	}
	
	public String Screenshot(String test_method_Name) throws IOException {
		String timestamp= new SimpleDateFormat("yyyy-mm-dd-hh-mm-ss").format(new Date());
	   TakesScreenshot ts= (TakesScreenshot)driver;
	   File source= ts.getScreenshotAs(OutputType.FILE);
	   String destination= System.getProperty("user.dir")+"\\Screenshots\\"+timestamp+test_method_Name+"img1.png";
	   try {
	   FileUtils.copyFile(source, new File(destination));
	   
	   }catch(Exception e) {
		   e.getMessage();
	   }
	return destination;
	}
		
	
	
	
}
