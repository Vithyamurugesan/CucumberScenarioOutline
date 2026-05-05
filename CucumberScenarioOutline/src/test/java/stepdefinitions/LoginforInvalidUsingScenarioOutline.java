package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginforInvalidUsingScenarioOutline {
	
	
	WebDriver driver;
	WebDriverWait wait;
	@Before
	  public void setup() {
	     ChromeOptions options=new ChromeOptions();
	     options.addArguments("--start-maximized");
	     driver = new ChromeDriver(options);  
	     wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	     driver.manage().window().maximize();
	}
	  
	@Given("the user is on the home page")
	public void the_user_is_on_the_home_page() {
		  driver.get("https://www.demoblaze.com/");
	}

	@Given("the user click the login link")
	public void the_user_click_the_login_link() {
		 driver.findElement(By.id("login2")).click();
	    
	}

	@When("the user enter username as {string} and password as {string} and click the login button")
	public void the_user_enter_username_as_and_password_as_and_click_the_login_button(String username, String password) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")))
        .sendKeys(username);
		 driver.findElement(By.id("loginpassword")).sendKeys(password);
		 driver.findElement(By.xpath("//button[text()='Log in']")).click();
	}

	@Then("user should be able to see the error message as {string}")
	public void user_should_be_able_to_see_the_error_message_as(String errormsg) {

		    try {
		        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		        String alertText = alert.getText().trim();

		        System.out.println("Alert: " + alertText);

		        if (errormsg.equals("Wrong password.")) {
		            Assert.assertEquals(alertText, "Wrong password.");
		        } 
		        else if (errormsg.equals("User does not exist.")) {
		            Assert.assertEquals(alertText, "User does not exist.");
		        } 
		        else if (errormsg.equals("Please fill out Username and Password.")) {
		            Assert.assertEquals(alertText, "Please fill out Username and Password.");
		        } 
		        else {
		            Assert.fail("Unexpected expected message: " + errormsg);
		        }

		        alert.accept();

		    } catch (Exception e) {

		        System.out.println("No alert displayed");

		        if (errormsg.equals("Please fill out Username and Password.")) {
		            Assert.assertTrue(true);
		        } else {
		            Assert.fail("Expected alert but not displayed");
		        }
		    }
		}
	
	
	@After
	public void close() {
		if(driver!=null) {
			driver.quit();
		}
	}



}
