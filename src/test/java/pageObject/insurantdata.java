package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import stepdefinition.hooks;

public class insurantdata
{
	WebDriver driver;
	
	public void proddata(WebDriver driver)
	{
		this.driver=hooks.driver;
	}
	
	
	public void fname(String s)
	{
		driver.findElement(By.id("firstname")).sendKeys(s);
	}
	
	public void lname(String s)
	{
		driver.findElement(By.id("lastname")).sendKeys(s);
	}
	
	public void dob(String s)
	{
		driver.findElement(By.id("birthdate")).sendKeys(s);
	}
	
	public void country(String s)
	{
		Select coun=new Select(driver.findElement(By.id("country")));
		coun.selectByVisibleText(s);
	}
	public void zip(String s)
	{
		driver.findElement(By.id("zipcode")).sendKeys(s);

	}
	
	public void occ(String s)
	{
		Select coun=new Select(driver.findElement(By.id("occupation")));
		coun.selectByVisibleText(s);
	}
	
	public void hobby(String s)
	{
		driver.findElement(By.id("bungeejumping")).click();
	}
}
