package TestCases;

import org.testng.annotations.Test;

import Base.TcBase;
import Pageobjects.LoginPage;

public class TC1_Login extends TcBase{
  
	@Test
	public void login() {
		LoginPage lp= new LoginPage(driver);
		//lp.loginbutton();
		lp.Enter_Username(rb.getString("urn"));
		lp.Enter_password(rb.getString("psd"));
		lp.Signin_button();
	}
	
}
