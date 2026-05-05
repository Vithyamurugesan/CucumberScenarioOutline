package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;

public class LoginMultipleDataTable {

    WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");
    }

    @Then("user enter invalid data and login will unsuccessfull")
    public void user_enter_invalid_data_and_login_will_unsuccessfull(DataTable dataTable) {
        System.out.println("Enter Credentials");
        List<Map<String, String>> user = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> form : user) {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("login2"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
            String userName = form.get("username");
            if (userName == null) userName = "";
            String password = form.get("password");
            if (password == null) password = "";
            driver.findElement(By.id("loginusername")).clear();
            driver.findElement(By.id("loginusername")).sendKeys(userName);
            driver.findElement(By.id("loginpassword")).clear();
            driver.findElement(By.id("loginpassword")).sendKeys(password);
            driver.findElement(By.xpath("//button[text()='Log in']")).click();
            String expectedMessage = form.get("errormsg");

            try {
                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                String actualMessage = alert.getText();

                System.out.println("Alert: " + actualMessage);

                Assert.assertEquals(actualMessage.trim(), expectedMessage.trim());

                alert.accept();

            } catch (Exception e) {

                System.out.println("No alert displayed");

                if (expectedMessage.equals("Please fill out Username and Password.")) {
                    Assert.assertTrue(true);
                } else {
                    Assert.fail("Expected alert but not displayed");
                }
            }

      
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='logInModal']//button[text()='Close']")))
                        .click();

                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("logInModal")));
            } catch (Exception ignored) {
            }
        }
    }

    @After
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
}