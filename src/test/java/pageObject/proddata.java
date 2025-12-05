package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import stepdefinition.hooks;

public class proddata 
{
	WebDriver driver;
	
	public void proddata(WebDriver driver)
	{
		this.driver=hooks.driver;
	}
	
	public void start(String s)
	{
		driver.findElement(By.xpath("//input[@id='startdate']")).sendKeys(s);
	}
	
	public void sum(String s)
	{
		Select sum2=new Select(driver.findElement(By.xpath("//select[@id='insurancesum']")));
		sum2.selectByVisibleText(s);
	}
	public void merit(String s)
	{
		Select sum2=new Select(driver.findElement(By.xpath("//select[@id='meritrating']")));
		sum2.selectByVisibleText(s);
		
	}
	public void damage(String s)
	{
		Select sum2=new Select(driver.findElement(By.xpath("//select[@id='damageinsurance']")));
		sum2.selectByVisibleText(s);
		
	}
	public void option(String s)
	{
		driver.findElement(By.xpath("//input[@id='EuroProtection']")).click();
	}
	public void court(String s)
	{
		Select sum2=new Select(driver.findElement(By.xpath("//select[@id='courtesycar']")));
		sum2.selectByVisibleText(s);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
}
