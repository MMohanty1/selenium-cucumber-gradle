package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleSteps {

    WebDriver driver;

    @Given("open browser")
    public void open_browser() {

        String mode = "auto";

        if (mode.equalsIgnoreCase("manual")) {

            System.out.println("Running with ChromeDriver 140");

            System.setProperty("webdriver.chrome.driver",
                    System.getProperty("user.dir") +
                            "/src/test/resources/drivers/chromedriver.exe");

        } else {

            System.out.println("Running with WebDriverManager");

            WebDriverManager.chromedriver().setup();
        }

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("go to google")
    public void go_to_google() {
        driver.get("https://www.google.com");
    }

    @And("search for {string}")
    public void search_for(String text) {
        driver.findElement(By.name("q")).sendKeys(text);
        driver.findElement(By.name("q")).submit();
    }

    @Then("close browser")
    public void close_browser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}