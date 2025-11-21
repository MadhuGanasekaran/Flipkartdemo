package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;

public class LoginSteps {
    WebDriver driver;

    @Given("I launch the browser")
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("I open Flipkart homepage")
    public void openHomepage() {
        driver.get("https://www.flipkart.com");
    }

    @Then("I should see the title")
    public void verifyTitle() {
        System.out.println("Page Title: " + driver.getTitle());
        driver.quit();
    }
}
