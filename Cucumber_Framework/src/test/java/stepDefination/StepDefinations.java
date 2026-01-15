package stepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefinations {
	WebDriver driver;
	@Given("user navigates url {string} in a browser")
	public void user_navigates_url_in_a_browser(String url) 
	{
	    driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get(url);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Then("verify login button displayed")
	public void verify_login_button_displayed() {
	    if(driver.findElement(By.name("Submit")).isDisplayed())
	    {
	    	//System.out.println("Login button is displayed");
	    	Reporter.log("Login button is displayed",true); //using testng
	    }
	}

	@When("enter user as {string}")
	public void enter_user_as(String user) {
	    driver.findElement(By.name("txtUsername")).sendKeys(user);
	}

	@When("enter password as {string}")
	public void enter_password_as(String pass) {
		driver.findElement(By.name("txtPassword")).sendKeys(pass);
	}

	@When("i click login button")
	public void i_click_login_button() {
		driver.findElement(By.name("Submit")).click();
	}

	@Then("i verify url contains dashboard text")
	public void i_verify_url_contains_dashboard_text() {
	    String expected = "dashboard";
	    String actual = driver.getCurrentUrl();
	    if(actual.contains(expected))
	    {
	    	//System.out.println("valid credentials");
	    	Reporter.log("Valid Credentials",true);
	    }
	    else
	    {
	    	String Err_msg=driver.findElement(By.id("spanMessage")).getText();
	    	//System.out.println(Err_msg);
	    	Reporter.log(Err_msg,true); //using testng
	    }
	}

	@When("i close browser")
	public void i_close_browser() {
	    driver.quit();
	}



}
