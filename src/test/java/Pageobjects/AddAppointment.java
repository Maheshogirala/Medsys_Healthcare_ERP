package Pageobjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import Base.PoBase;

public class AddAppointment extends PoBase {
public static WebDriver driver;

public AddAppointment(WebDriver driver) {
	super(driver);
}

@FindBy(xpath="//span[text()='Front Office']") WebElement frontoffice;
@FindBy(xpath="//a[text()=' Add Appointment']") WebElement addappoinment;
@FindBy(xpath="//select[@id='add_patient_report_id']") WebElement selectpatient;
@FindBy(xpath="//select[@id='gender']") WebElement selectgender;
@FindBy(xpath="//select[@name='doctor']") WebElement selectdoctor;
@FindBy(xpath="(//button[@class='close pt4'])[1]") WebElement cancle1;
@FindBy(xpath="//button[@id='formaddbtn']") WebElement save;
public void frontoffice() {
	frontoffice.click();
}
public void addapoinmentlink() {
	addappoinment.click();
}
public void selctpatient() {
	Select sc= new Select(selectpatient);
	sc.selectByIndex(2);
}
public void selctgender() {
	Select sc= new Select(selectgender);
	sc.selectByIndex(1);
}

public void selctdoctor() {
	Select sc= new Select(selectdoctor);
	sc.selectByIndex(2);
}
public void cancle() {
	cancle1.click();
}
public void svaebutton() {
//JavascriptExecutor j= (JavascriptExecutor)driver;
//js.executeScript("arguments[0].click()", cancle1);
// //cancle.click();
	
	save.click();
}

}



