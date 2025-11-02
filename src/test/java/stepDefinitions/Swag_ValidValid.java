package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Swag_ValidValid
{
	WebDriver driver;
	@Given("User is on SwagLabs Login Page")
	public void user_is_on_swag_labs_login_page() 
	{
		System.setProperty("webdriver.chrome.driver", "D:\\Oct2025 Batch Selenium\\chromedriver.exe");
		driver = new ChromeDriver(); // Object Creation
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
	}

	@When("User enters valid {string} and valid {string}")
	public void user_enters_valid_and_valid(String string, String string2) throws InterruptedException 
	{
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		Thread.sleep(2000);
	}

	@And("Clicks on Login Button")
	public void clicks_on_login_button() throws InterruptedException
	{
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2000);
	}

	@Then("User should be logged in successfully")
	public void user_should_be_logged_in_successfully() throws InterruptedException 
	{
		if (driver.getCurrentUrl().contains("inventory.html")) 
		{
			System.out.println("Login Successful - Passed");
		}
		else 
		{
			System.out.println("Login Failed - Failed");
		}
		Thread.sleep(2000);
	    driver.quit();
	}


	
}
