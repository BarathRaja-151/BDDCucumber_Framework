package org.stepdefinitions;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrangeHrmLoginPage {
	
	WebDriver driver;
	
	@Before(value="@sanity",order=0)
	public void browsersetUp() {
		
		driver = new ChromeDriver();
		
	}
	
	@Before(order=1)
	public void launchUrl() {
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	@Given("user having an existing account")
	public void user_having_an_existing_account() {
		
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

	@When("user enter the username")
	public void user_enter_the_username() {
		
		driver.findElement(By.name("username")).sendKeys("Admin");

	}

	@When("user enter the password")
	public void user_enter_the_password() {
		
		driver.findElement(By.name("password")).sendKeys("admin123");

	    
	}

	@When("user click the login button")
	public void user_click_the_login_button() {
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	    
	}

	@Then("user on the login page")
	public void user_on_the_login_page() {
		
		 Assert.assertEquals("OrangeHRM", driver.getTitle());

	   
	}
	
	@After(order=2)
	public void beforetear() {
		
		System.out.println("Before tear down");
		
	}
	
	@After(order=1)
	public void teardown() {
		driver.quit();
	}



	
	

}
