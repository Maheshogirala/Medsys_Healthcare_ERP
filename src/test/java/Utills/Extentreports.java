package Utills;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Base.TcBase;

public class Extentreports implements ITestListener{
public static ExtentSparkReporter sp;
public static ExtentReports reports;
public static ExtentTest test;
// set time stamp 
String timestamp= new SimpleDateFormat("yyyy-mm-dd-hh-mm-ss").format(new Date());

public void onStart(ITestContext context) {
    sp= new ExtentSparkReporter(System.getProperty("user.dir")+"\\Extentreports\\"+timestamp+"report1.html");
    sp.config().setDocumentTitle("QA Automation Testing");
    sp.config().setReportName("Regration Testing");
    sp.config().setTheme(Theme.STANDARD);
    
    // using reports set common parameters
    reports=new ExtentReports();
    reports.attachReporter(sp);
    reports.setSystemInfo("Qa Tester", "Mahesh");
    
  }
public void onTestSuccess(ITestResult result) {
    test= reports.createTest(result.getName());
    test.log(Status.PASS, "Test is passed");
  }
public void onTestFailure(ITestResult result) {
    test= reports.createTest(result.getName());
    test.log(Status.FAIL, "Test is Failed"+result.getName());
    try {
    String imagepath= new TcBase().Screenshot(result.getName());
    test.addScreenCaptureFromPath(imagepath);
    }catch(Exception e){
        e.getStackTrace();
    }
  }
public void onTestSkipped(ITestResult result) {
	test= reports.createTest(result.getName());
    test.log(Status.SKIP, "Test is Skipped"+result.getName());
  }

public void onFinish(ITestContext context) {
    reports.flush();
  }
	
}
