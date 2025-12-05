package utilities;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class ReportGenerator 
{
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeSuite
	public void before()
	{
		extent = new ExtentReports("C:\\ASSESSMENT\\mainassess\\Testreports\\reports.html",true);
		
	}
	
	@AfterSuite
	public void after()
	{
		extent.flush();
		extent.close();
	}
	
	public static void test(String testName, LogStatus status, String message)
	{
		test=extent.startTest(testName);
		test.log(status, message);
		extent.endTest(test);
		
	}
	
}
