package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class Screenshots 
{
	static int i=1;
	
	public static void takesScreenshot(WebDriver driver) throws IOException
	{
		System.out.println("Taking screenshot");
		File scrfile;
		scrfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(scrfile, new File ("C:\\ASSESSMENT\\mainassess\\Screenshots"+i+".jpeg"));
		i++;
	}
}
