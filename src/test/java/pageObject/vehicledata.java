package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import stepdefinition.hooks;

public class vehicledata 
{
	WebDriver driver;
	
	public void proddata(WebDriver driver)
	{
		this.driver=hooks.driver;
	}
	
	public void make(String s)
	{	
		Select make1=new Select(driver.findElement( By.id("make")));
		make1.selectByVisibleText(s);
		
	}
	
	public void engine(String s)
	{
		driver.findElement(By.id("engineperformance")).sendKeys(s);
	}
	
	public void date(String s)
	{
		driver.findElement(By.id("dateofmanufacture")).sendKeys(s);
	}
	
	public void seats(String s)
	{
		Select seat=new Select(driver.findElement( By.id("numberofseats")));
		seat.selectByVisibleText(s);
		
	}
	
	public void fuel(String s)
	{
		Select fuel=new Select (driver.findElement(By.id("fuel")));
		fuel.selectByVisibleText(s);
	}
	
	public void payload(String s)
	{
		driver.findElement(By.id("payload")).sendKeys(s);
	}
	
	public void cylinder(String s)
	{
		driver.findElement(By.id("cylindercapacity")).sendKeys(s);
	}
	
	public void weight(String s)
	{
		driver.findElement(By.id("totalweight")).sendKeys(s);
	}
	
	public void total(String s)
	{
		driver.findElement(By.id("totalweight")).sendKeys(s);
	}
	
	public void price(String s)
	{
		driver.findElement(By.id("listprice")).sendKeys(s);
	}
	
	public void mileage(String s)
	{
		driver.findElement(By.id("annualmileage")).sendKeys(s);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
}
