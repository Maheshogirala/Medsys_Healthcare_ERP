package TestCases;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sample_Test {
    public static WebDriver driver;
    public static void main(String[] args) {
    	driver=new ChromeDriver();
		driver.get("https://healthcare.w3testing.com/site/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("maheshogirala628@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("sindhu");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
		driver.findElement(By.xpath("//span[text()='Front Office']")).click();
		List<WebElement> aplist= driver.findElements(By.xpath("//table[@role='grid']/tbody/tr[@role='row']/td/a[@href='#']"));
	
         int ln= aplist.size();
         for(int i=0; i<ln; i++) {
        	 String alist=aplist.get(i).getText();
        	 System.out.println(alist);
        	 if(alist.equals("srikanth")) {
        		List<WebElement> statuslist= driver.findElements(By.xpath("//table[@role='grid']/tbody/tr[@role='row']/td/small"));
        		int sg= statuslist.size();
        		for(int j=0; j<sg; j++) {
        			String slist=statuslist.get(j).getText();
        			System.out.println(slist);
        			if(slist.equals("Pending")) {
        				JavascriptExecutor js= (JavascriptExecutor)driver;
        				js.executeScript("arguments[0].click()",driver.findElement(By.xpath("//a[@data-original-title='Approve Appointment']")) );
        				break;
        			}
        			
        		}
        	 }
        	 
         }
    
    
    
    
    
    }
	public static void adpatint() {
		// TODO Auto-generated method stub
		driver=new ChromeDriver();
		driver.get("https://healthcare.w3testing.com/site/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("maheshogirala628@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("sindhu");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.findElement(By.xpath("//span[text()='Setup']")).click();
        driver.findElement(By.xpath("//a[text()=' Patient']")).click();
        driver.findElement(By.xpath("//a[text()='  Add New Patient']")).click();
        JavascriptExecutor js= (JavascriptExecutor)driver;
       WebElement ename= driver.findElement(By.xpath("//input[@id='name']"));
        js.executeScript("arguments[0].setAttribute('value','Mahesh')", ename);
		//driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Mahesh");
		WebElement gendar	=driver.findElement(By.xpath("//select[@id='addformgender']"));
        Select sc=new Select(gendar);
        sc.selectByIndex(1);
        driver.findElement(By.xpath("//input[@id='birth_date']")).click();
        driver.findElement(By.xpath("(//table[@class='table table-condensed']/thead/tr[1]/th[@class='datepicker-switch'])[1]")).click();
	    while(true) {
	    	WebElement yre=driver.findElement(By.xpath("//div[@class='datepicker-months']/table/thead/tr/th[2]"));
	        String year=yre.getText();
	    System.out.println(year);
	    if(year.equals("1992")) {
	    	List<WebElement> mth=driver.findElements(By.xpath("//div[@class='datepicker-months']/table/tbody/tr/td/span"));
	         int ln= mth.size();
	         for(int i=0; i<ln; i++) {
	        	 String mlist=mth.get(i).getText();
	        	 System.out.println(mlist);
	        	 if(mlist.equals("Jun")) {
	        		 mth.get(i).click();
	        		 driver.findElement(By.xpath("(//div[@class='datepicker-days']/table/tbody/tr/td[@class='day'])[15]")).click();
	        	 }
	         }
	    }else {
	    	driver.findElement(By.xpath("//div[@class='datepicker-months']/table/thead/tr/th[1]")).click();
	    }
	    
	    
	    }
	}

}
