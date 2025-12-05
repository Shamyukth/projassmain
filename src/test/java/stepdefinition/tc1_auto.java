package stepdefinition;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.insurantdata;
import pageObject.proddata;
import pageObject.vehicledata;
import utilities.ReportGenerator;
import utilities.Screenshots;

public class tc1_auto 
{
	
	WebDriver driver;
	insurantdata obj1;
	proddata obj2;
	vehicledata obj3;
	
	@Given("the user in the automobile insurance page")
	public void the_user_in_the_automobile_insurance_page()
	{
	    driver=hooks.driver;
	    obj1=new insurantdata();
	    obj2=new proddata();
	    obj3=new vehicledata();
	    
	}
	
	@When("the user enter the vehicle data for the automobile {string}, {string},{string},{string},{string},{string},{string}")
	public void the_user_enter_the_vehicle_data_for_the_automobile(String string, String string2, String string3, String string4, String string5, String string6, String string7) 
	{
		driver.findElement(By.linkText("Automobile"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	    obj3.make(string);
	    obj3.engine(string2);
	    obj3.date(string3);
	    obj3.seats(string4);
	    obj3.fuel(string5);
	    obj3.price(string6);
	    obj3.mileage(string7);
	}
	
	@When("the user enter the insurant data for the automobile {string}, {string}, {string},{string},{string}, {string},{string}")
	public void the_user_enter_the_insurant_data_for_the_automobile(String string, String string2, String string3, String string4, String string5, String string6, String string7) 
	{
	   obj1.fname(string);
	   obj1.lname(string2);
	   obj1.dob(string3);
	   obj1.country(string4);
	   obj1.zip(string5);
	   obj1.occ(string6);
	   obj1.hobby(string7);
	}
	
	@When("the user enter the prod data for the automobile {string}, {string}, {string},{string},{string},{string}")
	public void the_user_enter_the_prod_data_for_the_automobile(String string, String string2, String string3, String string4, String string5, String string6) 
	{
		obj2.start(string);
		obj2.sum(string2);
		obj2.merit(string3);
		obj2.damage(string4);
		obj2.option(string5);
		obj2.court(string6);
	}
	
	@When("the user select the price option for the automobile")
	public void the_user_select_the_price_option_for_the_automobile()
	{
	   ReportGenerator.test("automobile", LogStatus.PASS, "Passed");
	}
	
	@Then("the user should able to see the quotation")
	public void the_user_should_able_to_see_the_quotation() throws IOException 
	{
	   Screenshots.takesScreenshot(hooks.driver);
	}

}
