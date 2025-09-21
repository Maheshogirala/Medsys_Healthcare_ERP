package TestCases;

import org.testng.annotations.Test;

import Base.TcBase;
import Pageobjects.AddAppointment;

public class TC3_AddAppointment extends TcBase {
	@Test
	public void Addappointment() {
		AddAppointment apa= new AddAppointment(driver);
		apa.frontoffice();
		apa.addapoinmentlink();
		apa.selctpatient();
		apa.selctgender();
		apa.selctdoctor();
		apa.cancle();
		//apa.svaebutton();
	}
	
	

}
