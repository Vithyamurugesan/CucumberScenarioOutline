package stepdefinitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;

public class LoginusingDataTable {
	
	WebDriver driver;
	WebDriverWait wait;
	@Before
	  public void setup() {
	     ChromeOptions options=new ChromeOptions();
	     options.addArguments("--start-maximized");
	     driver = new ChromeDriver(options);  
	     wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	     driver.manage().window().maximize();
	     driver.get("https://www.demoblaze.com/");
	   
	}
	@Given("the user is on the home page and the user click the login link")
	public void the_user_is_on_the_home_page_and_the_user_click_the_login_link() {
		  driver.findElement(By.id("login2")).click();
	  
	}

	   
	@When("the user enter valid credentials")
	public void the_user_enter_valid_credentials(DataTable dataTable) {
	   System.out.println("Credentials Entered");
	   
	   List<List<String>> loginform=dataTable.asLists(String.class);
	   String name=loginform.get(0).get(0);
	   String pass=loginform.get(0).get(1);
	   wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(name);
	   driver.findElement(By.id("loginpassword")).sendKeys(pass);
	   
			   
	}

	@When("the user click login button")
	public void the_user_click_login_button() {
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
	}

	@Then("user should be logged in successfully and user can see the Welcome username")
	public void user_should_be_logged_in_successfully_and_user_can_see_the_welcome_username() {
		 WebElement welcome = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
	     Assert.assertTrue(welcome.isDisplayed());
	     System.out.println("Login Successful: " + welcome.getText());
	}
	@After
	public void close() {
		if(driver!=null) {
			driver.quit();
		}
	}



}
