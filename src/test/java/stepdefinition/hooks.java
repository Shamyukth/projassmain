package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks
{
	public static WebDriver driver;
	
	@Before
	public void openPage()
	{
		if(driver==null)
		{
			driver=new EdgeDriver();
		}
		driver.get("https://sampleapp.tricentis.com/101/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@After
	public void closePage()
	{
		if(driver!=null)
		{
			driver.quit();
			driver=null;
		}
	}
	
	
}
