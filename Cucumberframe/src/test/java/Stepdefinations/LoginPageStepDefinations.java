package Stepdefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Clock;

public class LoginPageStepDefinations {
    private WebDriver driver;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.google.com/");  // Replace with real login URL
        driver.manage().window().maximize();
    }

    @When("user enter valid username and password")
    public void user_enter_valid_username_and_password() {
        // Example only; use actual locators from your login page
        driver.findElement(By.id("username")).sendKeys("testuser");
        driver.findElement(By.id("password")).sendKeys("testpass");
    }

    @When("click on login Button")
    public void click_on_login_button() {
        driver.findElement(By.id("login")).click(); // Replace with actual ID or locator
    }

    @Then("user is navigated to home page")
    public void user_is_navigated_to_home_page() {
        String expectedTitle = "Dashboard"; // Adjust to your expected post-login page title
        if (!driver.getTitle().contains(expectedTitle)) {
            throw new AssertionError("Home page not reached!");
        }
    }

    @Then("close the browser")
    public void close_the_browser() {
        //driver.quit();
    }
}