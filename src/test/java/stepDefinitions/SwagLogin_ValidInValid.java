package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SwagLogin_ValidInValid
{	
	WebDriver driver;
	@Given("The user is on the login page")
	public void the_user_is_on_the_login_page() 
	{
		System.setProperty("webdriver.chrome.driver", "D:\\Oct2025 Batch Selenium\\chromedriver.exe");
		driver = new ChromeDriver(); // Object Creation
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	@When("The user enters a valid username {string} valid password {string}")
	public void the_user_enters_a_valid_username_valid_password(String username,String password) throws InterruptedException 
	{
		driver.findElement(By.id("user-name")).sendKeys(username);
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys(password);
		Thread.sleep(2000);
	}

	@When("The user clicks the login button")
	public void the_user_clicks_the_login_button() throws InterruptedException 
	{
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2000);
	}

	@Then("The user should be redirected to the dashboard")
	public void the_user_should_be_redirected_to_the_dashboard() throws InterruptedException 
	{
		if (driver.getCurrentUrl().contains("inventory.html")) 
		{
			System.out.println("Login Successful - Passed");
		}
		else 
		{
			System.out.println("Login Failed - Passed");
		}
		Thread.sleep(2000);
	    driver.quit();
	}
}
