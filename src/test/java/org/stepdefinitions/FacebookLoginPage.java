package org.stepdefinitions;

import java.io.IOException;

import org.junit.Assert;
import org.openqa.selenium.By;
import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class FacebookLoginPage extends BaseTest {
	
	@Given("user having an existing facebook account")
	public void browserLaunch() throws IOException {
		
		initializeDriver();
		navigateToHomePage();
	}
	   
	
	@When("user enter the username in facebook login page")
	public void user_enter_the_username_in_facebook_login_page() {
		
		driver.findElement(By.name("email")).sendKeys("raja@123");
	   
	}
	@When("user enter the password in facebook login page")
	public void user_enter_the_password_in_facebook_login_page() {
		
		driver.findElement(By.name("pass")).sendKeys("raja");
	   
	}
	@When("user click the facebook login button")
	public void user_click_the_facebook_login_button() {
		
		driver.findElement(By.name("login")).click();
	   
	}
	@Then("user should be on the facebook error page")
	public void user_should_be_on_the_facebook_error_page() {
		
	Assert.assertEquals("Log in to Facebook", driver.getTitle());
		
	tearDown();
	    
	}
	
}
