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

public class tc2_camper 
{
	
	WebDriver driver;
	insurantdata obj1;
	proddata obj2;
	vehicledata obj3;
	
	@Given("the user in the camper insurance page")
	public void the_user_in_the_camper_insurance_page() 
	{
		 driver=hooks.driver;
		    obj1=new insurantdata();
		    obj2=new proddata();
		    obj3=new vehicledata();
	}
	
	@When("the user enter the vehicle data for the camper {string}, {string},{string},{string},{string},{string},{string},{string},{string}")
	public void the_user_enter_the_vehicle_data_for_the_camper(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9) 
	{
		driver.findElement(By.linkText("Camper"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		 obj3.make(string);
		    obj3.engine(string2);
		    obj3.date(string3);
		    obj3.seats(string4);
		    obj3.fuel(string5);
		    obj3.payload(string6);
		    obj3.weight(string7);
		    obj3.price(string8);
		    obj3.mileage(string9);
		    
		    driver.findElement(By.id("nextenterinsurantdata")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
	}
	
	
	@When("the user enter the insurant data for the camper {string}, {string}, {string},{string},{string}, {string},{string}")
	public void the_user_enter_the_insurant_data_for_the_camper(String string, String string2, String string3, String string4, String string5, String string6, String string7) 
	{
		obj1.fname(string);
		   obj1.lname(string2);
		   obj1.dob(string3);
		   obj1.country(string4);
		   obj1.zip(string5);
		   obj1.occ(string6);
		   obj1.hobby(string7);
	}
	
	@When("the user enter the prod data for the camper {string}, {string}, {string},{string}")
	public void the_user_enter_the_prod_data_for_the_camper(String string, String string2, String string3, String string4) 
	{
		obj2.start(string);
		obj2.sum(string2);
		obj2.damage(string3);
		obj2.court(string4);
	}
	
	@When("the user select the price option for the camper")
	public void the_user_select_the_price_option_for_the_camper() 
	{
		ReportGenerator.test("camper", LogStatus.PASS, "Valid");
	}
	
	@Then("the user should able to see the quotation for camper")
	public void the_user_should_able_to_see_the_quotation_for_camper() throws IOException 
	{
		Screenshots.takesScreenshot(hooks.driver);
	}
}
