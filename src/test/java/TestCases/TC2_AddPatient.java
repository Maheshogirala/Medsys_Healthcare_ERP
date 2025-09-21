package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.TcBase;
import Pageobjects.AddPatient;

public class TC2_AddPatient extends TcBase {
	@Test
	public void Addpatient() {
	
	AddPatient ap= new AddPatient(driver);
   ap.Setupnave();
   ap.addpatientoption();
   ap.AddNewPatient();
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='name']")));
   name.sendKeys(rb.getString("name"));
	ap.SelectGender(1);
	try {
	ap.DateofBirth(rb.getString("dateofyear"),rb.getString("dateofbirth"));
	}catch(Exception e) {
		e.getMessage();
	}
	ap.fileupload();
	
	ap.cancle();
}}
