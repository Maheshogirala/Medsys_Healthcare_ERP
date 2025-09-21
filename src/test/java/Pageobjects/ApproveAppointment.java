package Pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Base.PoBase;

public class ApproveAppointment extends PoBase {
public static WebDriver driver;
public ApproveAppointment(WebDriver driver) {
	super(driver);
}
@FindBy(xpath="//table[@role='grid']/tbody/tr[@role='row']/td/a[@href='#']")List<WebElement> appL;	
@FindBy(xpath="//table[@role='grid']/tbody/tr[@role='row']/td/small")List<WebElement> appS;
@FindBy(xpath="//a[@data-original-title='Approve Appointment']")List<WebElement> approve;
@FindBy(xpath="(//a[@data-original-title='Approve Appointment'])[2]") WebElement approvedbutton;
@FindBy(xpath="//a[@data-original-title='Approve Appointment']")WebElement app;


public void approvedappointment() {
	System.out.println("Approve Appoinment");
	int aplist=appL.size();
	System.out.println(aplist);
	for(int i=0; i<aplist; i++) {
		String names=appL.get(i).getText();
		System.out.println(names);
		if(names.equals("sim")) {
		int status=appS.size();
		  for(int j=0; j<status; j++) {
			  String statuslist=appS.get(j).getText();
			  System.out.println(statuslist);
			  if(statuslist.equals("Pending")) {
				  app.click();
			  }
		  }
		}
		
	}
}


}
