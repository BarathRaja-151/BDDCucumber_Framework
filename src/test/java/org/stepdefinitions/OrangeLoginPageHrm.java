package org.stepdefinitions;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrangeLoginPageHrm {
	
	WebDriver driver;
	
	@Given("user is on orange login page hrm")
	public void user_is_on_orange_login_page_hrm() {
		
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	   
	}

	@When("user enter the username {string} for orange login page hrm")
	public void user_enter_the_username_for_orange_login_page_hrm(String username) {
		
		driver.findElement(By.name("username")).sendKeys(username);
	    
	}

	@When("user enter the password {string} for orange login page hrm")
	public void user_enter_the_password_for_orange_login_page_hrm(String password) {
		
		driver.findElement(By.name("password")).sendKeys(password);
	    
	}

	@When("user clicks the login button in orange login page hrm")
	public void user_clicks_the_login_button_in_orange_login_page_hrm() {
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	   
	}

	@Then("user should be in the orange home page hrm")
	public void user_should_be_in_the_orange_home_page_hrm() {
		
		String text = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
		
		Assert.assertTrue("user not in home page", text.contains("Dashboard"));
		
	
				driver.quit();
			}
			
		}
		
	

	    
	

	

	


