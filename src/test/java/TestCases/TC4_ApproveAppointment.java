package TestCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base.TcBase;
import Pageobjects.ApproveAppointment;


public class TC4_ApproveAppointment extends TcBase{
   public static WebDriver driver;
	@Test
   public void approveappoint() throws InterruptedException {
		ApproveAppointment approve= new ApproveAppointment(driver);
		Thread.sleep(4000);
		approve.approvedappointment();
	
	}
}
