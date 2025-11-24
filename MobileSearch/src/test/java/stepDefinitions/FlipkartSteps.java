package stepDefinitions;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.ExcelReader;

public class FlipkartSteps {
    WebDriver driver;

    @Given("I launch Flipkart")
    public void i_launch_flipkart() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com");
        // Close login popup if present
        try {
            driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
            Thread.sleep(50000);
        } catch (Exception e) {
            // ignore if popup not present
        }
    }

    @When("I search for product from excel {string} sheet {string}")
    public void i_search_for_product_from_excel(String fileName, String sheetName) throws Exception {
        String product = ExcelReader.getCellValue(fileName, sheetName, 0, 0);
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys(product);
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(50000);
    }

    @Then("I take screenshot of search results")
    public void i_take_screenshot_of_search_results() throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("target/searchResult.png");
        org.apache.commons.io.FileUtils.copyFile(src, dest);
    }

    @Then("I open the first product link")
    public void i_open_the_first_product_link() {
        driver.findElement(By.xpath("//a[@class='CGtC98']")).click();
    }
}