package stepdefinitions;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginSteps {
    WebDriver driver;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com/"); // replace with real URL
    }

    @When("User enters valid username and password")
    public void user_enters_credentials() {
        driver.findElement(By.id("email")).sendKeys("testuser");
        driver.findElement(By.id("pass")).sendKeys("password");
    }

    @When("clicks login button")
    public void clicks_login_button() {
        driver.findElement(By.name("login")).click();
    }



}
