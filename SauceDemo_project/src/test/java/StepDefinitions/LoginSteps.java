package StepDefinitions;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class LoginSteps {
	
	private WebDriver driver;
	
	public LoginSteps()
	{
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
	}

	@Given("user has launched url {string}")
	public void user_has_launched_url(String url) {
	
		driver.get(url);
	    
	}

	@When("user has entered Credentials")
	public void user_has_entered_credentials(DataTable table) throws Throwable {
	    
		List<Map<String,String>> credentials=table.asMaps(String.class,String.class);
		driver.findElement(By.id("user-name")).sendKeys(credentials.get(0).get("UserName"));
		driver.findElement(By.id("password")).sendKeys(credentials.get(0).get("Password"));
		
		/*
		for(Map<String,String>userdetails:credentials) // multiple set of data then go for loop 
		{
			
			driver.findElement(By.id("user-name")).clear();
			driver.findElement(By.id("user-name")).sendKeys(userdetails.get("UserName"));
			
			driver.findElement(By.id("password")).clear();
			driver.findElement(By.id("password")).sendKeys(userdetails.get("Password"));
		Thread.sleep(2000);
			
		}
		*/
		
		
	}

	@When("click on login button")
	public void click_on_login_button() {
	   
		
		driver.findElement(By.id("login-button")).click();
	}

	@Then("user able to see the dashboard page {string}")
	public void user_able_to_see_the_dashboard_page(String Products) {
	   
		
		
		
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Products']")).isDisplayed());
		
		driver.close();
	}



	
}
