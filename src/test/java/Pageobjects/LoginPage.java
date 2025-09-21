package Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Base.PoBase;

public class LoginPage extends PoBase {
public static WebDriver driver;

public LoginPage(WebDriver driver) {
	super(driver);
}
	@FindBy(xpath="//a[text()='Login']") WebElement login;
	@FindBy(xpath="//input[@id='email']") WebElement username;
	@FindBy(xpath="//input[@id='password']") WebElement password;
	@FindBy(xpath="//button[@type='submit']") WebElement signin;
	
	public void loginbutton() {
		login.click();
	}
	public void Enter_Username(String uname) {
		username.sendKeys(uname);
	}
	public void Enter_password(String psd) {
		password.sendKeys(psd);
	}
	public void Signin_button() {
		signin.click();
	}
}
