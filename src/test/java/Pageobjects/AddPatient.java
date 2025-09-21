package Pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import Base.PoBase;

public class AddPatient extends PoBase {
   public static WebDriver driver;
	public AddPatient(WebDriver driver) {
	  super(driver);
	}
	@FindBy(xpath="//span[text()='Setup']") WebElement setup;
	@FindBy(xpath="//a[text()=' Patient']")WebElement adpa;
	@FindBy(xpath="//a[text()='  Add New Patient']")WebElement adnpa;
	@FindBy(xpath="//input[@id='name']")WebElement name;
	@FindBy(xpath="(//input[@name='guardian_name'])[2]")WebElement gname;
	@FindBy(xpath="//select[@id='addformgender']")WebElement gendar;
	@FindBy(xpath="//input[@id='birth_date']")WebElement birth;
	@FindBy(xpath="//input[@id='age_year']")WebElement age;
	@FindBy(xpath="//select[@id='blood_groups']")WebElement blodgroup;
	@FindBy(xpath="//input[@id='file']")WebElement photo;
	@FindBy(xpath="//input[@id='addformemail']")WebElement email;
	@FindBy(xpath="//div[@class='datepicker-months']/table/thead/tr/th[1]")WebElement lefterrow;
	//
	@FindBy(xpath="//div[@class='datepicker-days']/table/thead/tr[1]/th[2]")WebElement yrmh;
	@FindBy(xpath="//div[@class='datepicker-months']/table/thead/tr[1]/th[2]")WebElement cyear;
	@FindBy(xpath="//div[@class='datepicker-months']/table/tbody/tr/td/span") List<WebElement> cmonth;
	@FindBy(xpath="//div[@class='datepicker-days']/table/tbody/tr/td[@class='day']") List<WebElement> cdate;
	//
	@FindBy(xpath="//input[@id='file']")WebElement fileupload;
	@FindBy(xpath="//button[@id='formaddpabtn']") WebElement save;
	@FindBy(xpath="(//button[text()='×'])[3]") WebElement cancle;
	public void Setupnave() {
		setup.click();
	}
	public void addpatientoption() {
		adpa.click();
	}
	
	public void AddNewPatient() {
		adnpa.click();
	}
	
	public void EnterName(String name1) {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("argument[0].setAttribute('value',name1", name);
		//name.sendKeys(name1);
	}
	
	public void SelectGender(int in) {
		Select sc= new Select(gendar);
		sc.selectByIndex(in);
	}
	
	@SuppressWarnings("unlikely-arg-type")
	public void DateofBirth(String year, String date) {
		birth.click();
		yrmh.click();
		while(true) {
			String currentyear= cyear.getText();
			if(currentyear.equals(year)){
				int ln=cmonth.size();
				for(int i=0; i<ln; i++) {
					String monthl=cmonth.get(i).getText();
					System.out.println(monthl);
					if(monthl.equals("Jun")) {
						cmonth.get(i).click();
						int cd=cdate.size();
						for(WebElement datelist:cdate ) {
							String dlist= datelist.getText();
							System.out.println(dlist);
							if(dlist.equals(date)) {
								datelist.click();
							}
						}
					}
				}
			break;
			}else {
				lefterrow.click();
			}
		}
		
	}
	
	public void fileupload() {
		fileupload.sendKeys("C:\\Users\\Personal\\eclipse-workspace2\\Medsys_HealthCare\\img\\ig.jpg");
	}
	public void savebutton() {
		save.click();
	}
	public void cancle() {
//		JavascriptExecutor js= (JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click()", cancle);
     cancle.click();
	}
}
