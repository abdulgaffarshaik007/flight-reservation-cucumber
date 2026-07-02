package stepdefinitions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlightReservation 
{

	public static WebDriver driver;
	
	@Given("i open browser with url {string}")
	public void i_open_browser_with_url(String url) 
	{
	    System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
	    driver = new ChromeDriver();
	    driver.manage().deleteAllCookies();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	    driver.get(url);		
	}
	
	@Then("i should see login page")
	public void i_should_see_login_page() 
	{
	    if(driver.getTitle().toLowerCase().contains("login"))
	    {
	    		System.out.println("System displayed Login Page");
	    }
	}
	
	@When("i click register link")
	public void i_click_register_link() 
	{
	    driver.findElement(By.linkText("Register")).click();
	}
	
	@Then("i should see new user registration page")
	public void i_should_see_new_user_registration_page() 
	{
	    if(driver.getTitle().toLowerCase().contains("registration"))
	    {
	    	System.out.println("System displayed User Registration Page");
	    }
	}
	
	@When("i enter name as {string}")
	public void i_enter_name_as(String name) 
	{
	    driver.findElement(By.id("name")).sendKeys(name);
	}
	
	@When("i enter contact number as {string}")
	public void i_enter_contact_number_as(String contact) 
	{
	    driver.findElement(By.id("contact")).sendKeys(contact);
	}
	
	@When("i enter email id as {string}")
	public void i_enter_email_id_as(String email) 
	{
	    driver.findElement(By.id("email")).sendKeys(email);
	}
	@When("i enter password as {string}")
	public void i_enter_password_as(String pword) 
	{
	    driver.findElement(By.name("password")).sendKeys(pword);
	}
	
	@When("i select gender as {string}")
	public void i_select_gender_as(String gender) 
	{
	    driver.findElement(By.name("gender")).sendKeys(gender);
	}
	
	@When("i enter dob as {string}")
	public void i_enter_dob_as(String dob) 
	{
	    driver.findElement(By.name("dob")).sendKeys(dob);
	}
	
	@When("i accept privacy policy")
	public void i_accept_privacy_policy() 
	{
	    driver.findElement(By.id("flexCheckChecked")).click();
	}
	
	@When("i click register")
	public void i_click_register() 
	{
	    driver.findElement(By.xpath("//input[@value='Register']")).click();
	}
	
	@Then("i should see user registration successful")
	public void i_should_see_user_registration_successful() 
	{
	    String msg = driver.findElement(By.xpath("/html/body/div/div[2]/div/div[1]/h4")).getText().toLowerCase();
	    if(msg.contains("successfully registered"))
	    {
	    		System.out.println("New User Registered Successfully");
	    }
	}
	
	@When("i close browser")
	public void i_close_browser() 
	{
	    driver.close();
	}
	
	@When("i enter username as {string}")
	public void i_enter_username_as(String uname)
	{
	    driver.findElement(By.name("email")).sendKeys(uname);
	}
	
	@When("i enter login password as {string}")
	public void i_enter_login_password_as(String pword) 
	{
	    driver.findElement(By.name("password")).sendKeys(pword);
	}
	
	@When("i click signin")
	public void i_click_signin() 
	{
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	
	@Then("i should see user dashboard")
	public void i_should_see_user_dashboard() 
	{
	    if(driver.getTitle().toLowerCase().contains("dashboard"))
	    {
	    		System.out.println("System displayed User Dashboard");
	    }
	}
	
	@When("i click logout")
	public void i_click_logout() 
	{
	    driver.findElement(By.xpath("//ul/li[2]/div/a/i")).click();
	    driver.findElement(By.linkText("Logout")).click();
	}
	
	@Then("i should see error message")
	public void i_should_see_error_message()
	{
	    String msg = driver.findElement(By.xpath("/html/body/div/div[2]/div/div[1]/h4")).getText().toLowerCase();
	    if(msg.contains("invalid login"))
	    {
	    		System.out.println("System displaying expected error message");
	    }
	}
	
	

	@Then("i should see homepage")
	public void i_should_see_homepage() {
	    System.out.println("my own method to test glue & step definations");
	}


	
}
